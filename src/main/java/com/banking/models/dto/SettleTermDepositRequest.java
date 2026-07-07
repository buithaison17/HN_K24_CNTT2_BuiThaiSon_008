package com.banking.models.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SettleTermDepositRequest {
    private LocalDate settlementDate; // Ngày tất toán thực tế (tùy chọn, mặc định là ngày hôm nay)
}
