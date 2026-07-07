package com.banking.models.services;

import com.banking.exceptions.BusinessException;
import com.banking.models.constant.TermDepositStatus;
import com.banking.models.dto.OpenTermDepositRequest;
import com.banking.models.dto.SettleTermDepositRequest;
import com.banking.models.dto.TermDepositResponse;
import com.banking.models.entities.BankAccount;
import com.banking.models.entities.TermDeposit;
import com.banking.models.repositories.BankAccountRepository;
import com.banking.models.repositories.TermDepositRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class TermDepositService {

    private final TermDepositRepository termDepositRepository;
    private final BankAccountRepository bankAccountRepository;

    // Lãi suất không kỳ hạn mặc định (0.1%/năm)
    private static final BigDecimal NON_TERM_RATE = BigDecimal.valueOf(0.1); // 0.1%

    @Transactional
    public TermDepositResponse openTermDeposit(OpenTermDepositRequest request) {
        BankAccount bankAccount = bankAccountRepository.findById(request.getBankAccountId())
                .orElseThrow(() -> new BusinessException(404, "Bank account not found"));

        // Kiểm tra xem tài khoản thanh toán có hoạt động không
        if (bankAccount.getStatus() != BankAccount.AccountStatus.ACTIVE) {
            throw new BusinessException(400, "Bank account is not active");
        }

        // Kiểm tra xem số dư có đủ không
        if (bankAccount.getBalance().compareTo(request.getPrincipal()) < 0) {
            throw new BusinessException(400, "Insufficient balance in bank account");
        }

        // Xác định lãi suất dựa trên kỳ hạn nếu không truyền vào
        BigDecimal interestRate = request.getInterestRate();
        if (interestRate == null) {
            switch (request.getTermMonths()) {
                case 1:
                    interestRate = BigDecimal.valueOf(3.00); // 3.0% / năm
                    break;
                case 6:
                    interestRate = BigDecimal.valueOf(4.50); // 4.5% / năm
                    break;
                case 12:
                    interestRate = BigDecimal.valueOf(5.50); // 5.5% / năm
                    break;
                default:
                    interestRate = BigDecimal.valueOf(3.00); // Mặc định kỳ hạn khác là 3.0% / năm
                    break;
            }
        }

        LocalDate depositDate = request.getDepositDate() != null ? request.getDepositDate() : LocalDate.now();
        LocalDate maturityDate = depositDate.plusMonths(request.getTermMonths());

        // Khấu trừ số dư tài khoản thanh toán
        bankAccount.setBalance(bankAccount.getBalance().subtract(request.getPrincipal()));
        bankAccountRepository.save(bankAccount);

        // Tạo sổ tiết kiệm mới
        TermDeposit termDeposit = TermDeposit.builder()
                .principal(request.getPrincipal())
                .interestRate(interestRate)
                .depositDate(depositDate)
                .maturityDate(maturityDate)
                .termMonths(request.getTermMonths())
                .status(TermDepositStatus.ACTIVE)
                .bankAccount(bankAccount)
                .build();

        TermDeposit savedDeposit = termDepositRepository.save(termDeposit);

        return mapToResponse(savedDeposit);
    }

    @Transactional
    public TermDepositResponse settleTermDeposit(Long id, SettleTermDepositRequest request) {
        TermDeposit termDeposit = termDepositRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "Term deposit not found"));

        // Kiểm tra xem sổ đã tất toán chưa
        if (termDeposit.getStatus() == TermDepositStatus.SETTLED) {
            throw new BusinessException(400, "Sổ tiết kiệm đã được tất toán trước đó");
        }

        LocalDate settlementDate = request.getSettlementDate() != null ? request.getSettlementDate() : LocalDate.now();

        // Kiểm tra ngày tất toán không được trước ngày gửi
        if (settlementDate.isBefore(termDeposit.getDepositDate())) {
            throw new BusinessException(400, "Settlement date cannot be before deposit date");
        }

        BankAccount bankAccount = termDeposit.getBankAccount();
        // Kiểm tra tài khoản nhận lại tiền có hoạt động không
        if (bankAccount.getStatus() != BankAccount.AccountStatus.ACTIVE) {
            throw new BusinessException(400, "Associated bank account is not active");
        }

        BigDecimal principal = termDeposit.getPrincipal();
        BigDecimal interestEarned;

        // So sánh ngày tất toán thực tế với ngày đáo hạn
        if (settlementDate.isBefore(termDeposit.getMaturityDate())) {
            // Rút trước hạn (dù chỉ 1 ngày): Áp dụng lãi suất không kỳ hạn 0.1%/năm cho toàn bộ số ngày thực tế gửi
            long actualDays = ChronoUnit.DAYS.between(termDeposit.getDepositDate(), settlementDate);
            interestEarned = calculateInterestFormula(principal, NON_TERM_RATE, actualDays);
        } else {
            // Rút đúng hạn hoặc sau hạn:
            // 1. Tính lãi trong hạn: từ ngày gửi tới ngày đáo hạn ở mức lãi suất ban đầu
            long termDays = ChronoUnit.DAYS.between(termDeposit.getDepositDate(), termDeposit.getMaturityDate());
            BigDecimal termInterest = calculateInterestFormula(principal, termDeposit.getInterestRate(), termDays);

            // 2. Tính lãi quá hạn (nếu có): từ ngày đáo hạn tới ngày tất toán thực tế ở mức lãi suất không kỳ hạn (0.1%/năm)
            long overdueDays = ChronoUnit.DAYS.between(termDeposit.getMaturityDate(), settlementDate);
            BigDecimal overdueInterest = BigDecimal.ZERO;
            if (overdueDays > 0) {
                overdueInterest = calculateInterestFormula(principal, NON_TERM_RATE, overdueDays);
            }

            interestEarned = termInterest.add(overdueInterest);
        }

        BigDecimal totalAmountReturned = principal.add(interestEarned);

        // Cộng tiền lại vào tài khoản thanh toán
        bankAccount.setBalance(bankAccount.getBalance().add(totalAmountReturned));
        bankAccountRepository.save(bankAccount);

        // Cập nhật thông tin tất toán trên sổ tiết kiệm
        termDeposit.setStatus(TermDepositStatus.SETTLED);
        termDeposit.setSettlementDate(settlementDate);
        termDeposit.setInterestEarned(interestEarned);
        termDeposit.setTotalAmountReturned(totalAmountReturned);
        TermDeposit settledDeposit = termDepositRepository.save(termDeposit);

        return mapToResponse(settledDeposit);
    }

    private BigDecimal calculateInterestFormula(BigDecimal principal, BigDecimal ratePerYear, long days) {
        if (days <= 0) {
            return BigDecimal.ZERO.setScale(4, RoundingMode.HALF_UP);
        }
        // Công thức tính lãi chuẩn xác: Gốc * (Lãi suất năm / 100) * (Số ngày gửi / 365)
        BigDecimal rateDecimal = ratePerYear.divide(BigDecimal.valueOf(100), 8, RoundingMode.HALF_UP);
        return principal.multiply(rateDecimal)
                .multiply(BigDecimal.valueOf(days))
                .divide(BigDecimal.valueOf(365), 4, RoundingMode.HALF_UP);
    }

    private TermDepositResponse mapToResponse(TermDeposit deposit) {
        return TermDepositResponse.builder()
                .id(deposit.getId())
                .principal(deposit.getPrincipal())
                .interestRate(deposit.getInterestRate())
                .depositDate(deposit.getDepositDate())
                .maturityDate(deposit.getMaturityDate())
                .termMonths(deposit.getTermMonths())
                .status(deposit.getStatus())
                .settlementDate(deposit.getSettlementDate())
                .interestEarned(deposit.getInterestEarned())
                .totalAmountReturned(deposit.getTotalAmountReturned())
                .bankAccountId(deposit.getBankAccount().getId())
                .accountNumber(deposit.getBankAccount().getAccountNumber())
                .build();
    }
}
