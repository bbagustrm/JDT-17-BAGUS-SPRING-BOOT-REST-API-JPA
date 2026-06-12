package org.indivaragroup.jdt17.rest.api.service;

import org.indivaragroup.jdt17.rest.api.dto.TransactionResponse;
import org.indivaragroup.jdt17.rest.api.entity.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface TransactionService {

    Page<TransactionResponse> findAllTransactions(
            Pageable pageable
    );

    Page<TransactionResponse> findTransactionsByAccountId(
            UUID accountId,
            Pageable pageable
    );

    Page<TransactionResponse> findTransactionsByAccountIdAndType(
            UUID accountId,
            TransactionType type,
            Pageable pageable
    );
}
