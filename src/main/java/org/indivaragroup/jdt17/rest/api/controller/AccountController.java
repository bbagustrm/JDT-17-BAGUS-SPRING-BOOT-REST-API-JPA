package org.indivaragroup.jdt17.rest.api.controller;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.indivaragroup.jdt17.rest.api.dto.*;
import org.indivaragroup.jdt17.rest.api.service.AccountService;
import org.indivaragroup.jdt17.rest.api.util.RestApiResponseUtil;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    public RestApiResponse<AccountResponse> createAccount(@Valid @RequestBody AccountCreateRequest request) {
        AccountResponse response = accountService.createAccount(request);
        return RestApiResponseUtil.success(HttpStatus.CREATED, "Account created successfully", response);
    }

    @GetMapping("/{id}/balance")
    public RestApiResponse<BalanceResponse> getBalanceAccount(@PathVariable UUID id) {
        BalanceResponse response = accountService.getBalance(id);
        return RestApiResponseUtil.success(HttpStatus.OK, "Balance retrieved successfully", response);
    }

    @PostMapping("/{id}/topup")
    public RestApiResponse<AccountResponse> topupAccount(@PathVariable UUID id, @Valid @RequestBody AmountRequest amount) {
        AccountResponse response = accountService.topUp(id, amount);
        return RestApiResponseUtil.success(HttpStatus.OK, "Topup successfully", response);
    }

    @PostMapping("/{id}/withdraw")
    public RestApiResponse<AccountResponse> withdrawAccount(@PathVariable UUID id, @Valid @RequestBody AmountRequest amount) {
        AccountResponse response = accountService.withdraw(id, amount);
        return RestApiResponseUtil.success(HttpStatus.OK, "Withdraw successfully", response);
    }

    @PostMapping("/{id}/transfer")
    public RestApiResponse<TransferResponse> transferAccount(@PathVariable UUID id, @Valid @RequestBody TransferRequest amount) {
        TransferResponse response = accountService.transfer(id, amount);
        return RestApiResponseUtil.success(HttpStatus.OK, "Transfer successfully", response);
    }

}
