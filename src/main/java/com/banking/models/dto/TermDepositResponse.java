package com.banking.models.dto;

import com.banking.models.constant.TermDepositStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TermDepositResponse {
    private Long id;
    private BigDecimal principal;
    private BigDecimal interestRate;
    private LocalDate depositDate;
    private LocalDate maturityDate;
    private Integer termMonths;
    private TermDepositStatus status;
    private LocalDate settlementDate;
    private BigDecimal interestEarned;
    private BigDecimal totalAmountReturned;
    private Long bankAccountId;
    private String accountNumber;
}
