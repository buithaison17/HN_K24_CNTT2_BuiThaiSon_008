package com.banking.controllers;

import com.banking.advice.ApiResponse;
import com.banking.models.dto.OpenTermDepositRequest;
import com.banking.models.dto.SettleTermDepositRequest;
import com.banking.models.dto.TermDepositResponse;
import com.banking.models.services.TermDepositService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/term-deposits")
@RequiredArgsConstructor
public class TermDepositController {

    private final TermDepositService termDepositService;

    @PostMapping("/open")
    public ResponseEntity<ApiResponse<TermDepositResponse>> openTermDeposit(
            @Valid @RequestBody OpenTermDepositRequest request) {
        TermDepositResponse response = termDepositService.openTermDeposit(request);
        return ResponseEntity.ok(ApiResponse.success(response, "Open term deposit successfully"));
    }

    @PostMapping("/{id}/settle")
    public ResponseEntity<ApiResponse<TermDepositResponse>> settleTermDeposit(
            @PathVariable Long id,
            @RequestBody(required = false) SettleTermDepositRequest request) {
        SettleTermDepositRequest actualRequest = request != null ? request : new SettleTermDepositRequest();
        TermDepositResponse response = termDepositService.settleTermDeposit(id, actualRequest);
        return ResponseEntity.ok(ApiResponse.success(response, "Settle term deposit successfully"));
    }
}
