package com.banking.models.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpenTermDepositRequest {

    @NotNull(message = "ID tài khoản ngân hàng không được để trống")
    private Long bankAccountId;

    @NotNull(message = "Số tiền gốc không được để trống")
    @DecimalMin(value = "100000.0", message = "Số tiền gốc tối thiểu để mở sổ tiết kiệm là 100,000 VND")
    private BigDecimal principal;

    @NotNull(message = "Kỳ hạn không được để trống")
    private Integer termMonths;

    private BigDecimal interestRate; // Nếu để trống, hệ thống sẽ tự động gán theo kỳ hạn

    private LocalDate depositDate; // Nếu để trống, mặc định là ngày hôm nay
}
