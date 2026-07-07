package com.banking;

import com.banking.exceptions.BusinessException;
import com.banking.models.constant.TermDepositStatus;
import com.banking.models.dto.OpenTermDepositRequest;
import com.banking.models.dto.SettleTermDepositRequest;
import com.banking.models.dto.TermDepositResponse;
import com.banking.models.entities.BankAccount;
import com.banking.models.entities.TermDeposit;
import com.banking.models.repositories.BankAccountRepository;
import com.banking.models.repositories.TermDepositRepository;
import com.banking.models.services.TermDepositService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TermDepositServiceTest {

    @Mock
    private TermDepositRepository termDepositRepository;

    @Mock
    private BankAccountRepository bankAccountRepository;

    @InjectMocks
    private TermDepositService termDepositService;

    private BankAccount bankAccount;
    private TermDeposit activeDeposit;
    private TermDeposit settledDeposit;

    @BeforeEach
    void setUp() {
        bankAccount = BankAccount.builder()
                .id(1L)
                .accountNumber("123456789")
                .balance(BigDecimal.valueOf(200000000.0000)) // 200tr
                .currency("VND")
                .accountType(BankAccount.AccountType.CHECKING)
                .status(BankAccount.AccountStatus.ACTIVE)
                .build();

        activeDeposit = TermDeposit.builder()
                .id(100L)
                .principal(BigDecimal.valueOf(100000000.0000)) // 100tr
                .interestRate(BigDecimal.valueOf(4.50)) // 4.5% / năm
                .depositDate(LocalDate.of(2026, 1, 1))
                .maturityDate(LocalDate.of(2026, 7, 1)) // 6 tháng
                .termMonths(6)
                .status(TermDepositStatus.ACTIVE)
                .bankAccount(bankAccount)
                .build();
    }

    @Test
    void testOpenTermDeposit_Success() {
        OpenTermDepositRequest request = OpenTermDepositRequest.builder()
                .bankAccountId(1L)
                .principal(BigDecimal.valueOf(100000000.0000))
                .termMonths(6)
                .interestRate(null) // Tự động gán 4.5%
                .depositDate(LocalDate.of(2026, 1, 1))
                .build();

        when(bankAccountRepository.findById(1L)).thenReturn(Optional.of(bankAccount));
        when(termDepositRepository.save(any(TermDeposit.class))).thenAnswer(invocation -> {
            TermDeposit td = invocation.getArgument(0);
            td.setId(100L);
            return td;
        });

        TermDepositResponse response = termDepositService.openTermDeposit(request);

        assertNotNull(response);
        assertEquals(100L, response.getId());
        assertEquals(TermDepositStatus.ACTIVE, response.getStatus());
        assertEquals(BigDecimal.valueOf(4.50), response.getInterestRate());
        assertEquals(LocalDate.of(2026, 7, 1), response.getMaturityDate());
        assertEquals(BigDecimal.valueOf(100000000.0000), bankAccount.getBalance()); // 200tr - 100tr = 100tr

        verify(bankAccountRepository, times(1)).save(bankAccount);
        verify(termDepositRepository, times(1)).save(any(TermDeposit.class));
    }

    @Test
    void testOpenTermDeposit_InsufficientBalance() {
        OpenTermDepositRequest request = OpenTermDepositRequest.builder()
                .bankAccountId(1L)
                .principal(BigDecimal.valueOf(300000000.0000)) // Cần 300tr nhưng chỉ có 200tr
                .termMonths(6)
                .build();

        when(bankAccountRepository.findById(1L)).thenReturn(Optional.of(bankAccount));

        BusinessException exception = assertThrows(BusinessException.class, () -> {
            termDepositService.openTermDeposit(request);
        });

        assertEquals(400, exception.getCode());
        assertEquals("Insufficient balance in bank account", exception.getMessage());
        verify(termDepositRepository, never()).save(any(TermDeposit.class));
    }

    @Test
    void testSettleTermDeposit_EarlyWithdrawal() {
        // Ngày tất toán: 2026-06-30 (trước ngày đáo hạn 2026-07-01 đúng 1 ngày)
        // Số ngày thực tế gửi: từ 2026-01-01 đến 2026-06-30 = 180 ngày
        // Lãi suất không kỳ hạn: 0.1%/năm
        // Công thức lãi: 100,000,000 * 0.001 * 180 / 365 = 49315.0685 VND
        SettleTermDepositRequest request = SettleTermDepositRequest.builder()
                .settlementDate(LocalDate.of(2026, 6, 30))
                .build();

        when(termDepositRepository.findById(100L)).thenReturn(Optional.of(activeDeposit));
        when(termDepositRepository.save(any(TermDeposit.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TermDepositResponse response = termDepositService.settleTermDeposit(100L, request);

        assertNotNull(response);
        assertEquals(TermDepositStatus.SETTLED, response.getStatus());
        assertEquals(LocalDate.of(2026, 6, 30), response.getSettlementDate());
        assertEquals(BigDecimal.valueOf(49315.0685), response.getInterestEarned());
        assertEquals(BigDecimal.valueOf(100049315.0685), response.getTotalAmountReturned());

        // Số dư tài khoản thanh toán tăng thêm gốc + lãi (200tr + 100,049,315.0685 = 300,049,315.0685)
        assertEquals(BigDecimal.valueOf(300049315.0685), bankAccount.getBalance());

        verify(bankAccountRepository, times(1)).save(bankAccount);
        verify(termDepositRepository, times(1)).save(activeDeposit);
    }

    @Test
    void testSettleTermDeposit_OnTimeAndLateWithdrawal() {
        // Ngày tất toán: 2026-07-05 (sau ngày đáo hạn 2026-07-01 đúng 4 ngày)
        // Số ngày gửi trong hạn: từ 2026-01-01 đến 2026-07-01 = 181 ngày
        // Lãi trong hạn: 100,000,000 * 0.045 * 181 / 365 = 2231506.8493 VND
        // Số ngày gửi quá hạn: từ 2026-07-01 đến 2026-07-05 = 4 ngày
        // Lãi quá hạn (không kỳ hạn 0.1%/năm): 100,000,000 * 0.001 * 4 / 365 = 1095.8904 VND
        // Tổng lãi: 2231506.8493 + 1095.8904 = 2232602.7397 VND
        SettleTermDepositRequest request = SettleTermDepositRequest.builder()
                .settlementDate(LocalDate.of(2026, 7, 05))
                .build();

        when(termDepositRepository.findById(100L)).thenReturn(Optional.of(activeDeposit));
        when(termDepositRepository.save(any(TermDeposit.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TermDepositResponse response = termDepositService.settleTermDeposit(100L, request);

        assertNotNull(response);
        assertEquals(TermDepositStatus.SETTLED, response.getStatus());
        assertEquals(LocalDate.of(2026, 7, 5), response.getSettlementDate());
        assertEquals(BigDecimal.valueOf(2232602.7397), response.getInterestEarned());
        assertEquals(BigDecimal.valueOf(102232602.7397), response.getTotalAmountReturned());

        // Số dư tài khoản thanh toán tăng (200tr + 102,232,602.7397 = 302,232,602.7397)
        assertEquals(BigDecimal.valueOf(302232602.7397), bankAccount.getBalance());

        verify(bankAccountRepository, times(1)).save(bankAccount);
        verify(termDepositRepository, times(1)).save(activeDeposit);
    }

    @Test
    void testSettleTermDeposit_AlreadySettled() {
        activeDeposit.setStatus(TermDepositStatus.SETTLED); // Sổ đã tất toán từ trước
        SettleTermDepositRequest request = SettleTermDepositRequest.builder().build();

        when(termDepositRepository.findById(100L)).thenReturn(Optional.of(activeDeposit));

        BusinessException exception = assertThrows(BusinessException.class, () -> {
            termDepositService.settleTermDeposit(100L, request);
        });

        assertEquals(400, exception.getCode());
        assertEquals("Sổ tiết kiệm đã được tất toán trước đó", exception.getMessage());
        verify(termDepositRepository, never()).save(any(TermDeposit.class));
    }
}
