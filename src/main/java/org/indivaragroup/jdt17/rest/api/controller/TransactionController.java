package org.indivaragroup.jdt17.rest.api.controller;

import lombok.RequiredArgsConstructor;
import org.indivaragroup.jdt17.rest.api.dto.PageResponse;
import org.indivaragroup.jdt17.rest.api.dto.RestApiResponse;
import org.indivaragroup.jdt17.rest.api.dto.TransactionResponse;
import org.indivaragroup.jdt17.rest.api.entity.TransactionType;
import org.indivaragroup.jdt17.rest.api.service.TransactionService;
import org.indivaragroup.jdt17.rest.api.util.RestApiResponseUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping
    public ResponseEntity<RestApiResponse<PageResponse<TransactionResponse>>>
    findAllTransactions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "transactionDate") String sort
    ) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(sort).descending());

        Page<TransactionResponse> transactions =
                transactionService.findAllTransactions(pageable);

        PageResponse<TransactionResponse> response =
                new PageResponse<>(
                        transactions.getContent(),
                        transactions.getNumber(),
                        transactions.getSize(),
                        transactions.getTotalElements(),
                        transactions.getTotalPages()
                );

        return ResponseEntity.ok(
                RestApiResponseUtil.success(
                        HttpStatus.OK,
                        "Transactions retrieved successfully",
                        response
                )
        );
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<RestApiResponse<PageResponse<TransactionResponse>>>
    findTransactionsByAccountId(
            @PathVariable UUID accountId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "transactionDate") String sort
    ) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(sort).descending());

        Page<TransactionResponse> transactions =
                transactionService.findTransactionsByAccountId(
                        accountId,
                        pageable
                );

        PageResponse<TransactionResponse> response =
                new PageResponse<>(
                        transactions.getContent(),
                        transactions.getNumber(),
                        transactions.getSize(),
                        transactions.getTotalElements(),
                        transactions.getTotalPages()
                );

        return ResponseEntity.ok(
                RestApiResponseUtil.success(
                        HttpStatus.OK,
                        "Account transactions retrieved successfully",
                        response
                )
        );
    }

    @GetMapping("/account/{accountId}/type")
    public ResponseEntity<RestApiResponse<PageResponse<TransactionResponse>>>
    findTransactionsByAccountIdAndType(
            @PathVariable UUID accountId,
            @RequestParam TransactionType type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "transactionDate") String sort
    ) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(sort).descending());

        Page<TransactionResponse> transactions =
                transactionService.findTransactionsByAccountIdAndType(
                        accountId,
                        type,
                        pageable
                );

        PageResponse<TransactionResponse> response =
                new PageResponse<>(
                        transactions.getContent(),
                        transactions.getNumber(),
                        transactions.getSize(),
                        transactions.getTotalElements(),
                        transactions.getTotalPages()
                );

        return ResponseEntity.ok(
                RestApiResponseUtil.success(
                        HttpStatus.OK,
                        "Account transactions by type retrieved successfully",
                        response
                )
        );
    }
}