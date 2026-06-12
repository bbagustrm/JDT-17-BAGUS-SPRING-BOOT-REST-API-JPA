package org.indivaragroup.jdt17.rest.api.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.indivaragroup.jdt17.rest.api.dto.TransactionResponse;
import org.indivaragroup.jdt17.rest.api.entity.Transaction;
import org.indivaragroup.jdt17.rest.api.entity.TransactionType;
import org.indivaragroup.jdt17.rest.api.repository.TransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    @Override
    public Page<TransactionResponse> findAllTransactions(Pageable pageable) {
        return transactionRepository
                .findAll(pageable)
                .map(this::mapToTransactionResponse);
    }

    @Override
    public Page<TransactionResponse>
    findTransactionsByAccountId(UUID accountId, Pageable pageable) {
        return transactionRepository
                .findByAccountId(accountId, pageable)
                .map(this::mapToTransactionResponse);
    }

    @Override
    public Page<TransactionResponse>
    findTransactionsByAccountIdAndType(UUID accountId, TransactionType type, Pageable pageable) {

        return transactionRepository
                .findByAccountIdAndType(
                        accountId,
                        type,
                        pageable
                )
                .map(this::mapToTransactionResponse);
    }

    private TransactionResponse mapToTransactionResponse(Transaction transaction) {

        return new TransactionResponse(
                transaction.getId(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getAdminFee(),
                transaction.getNetAmount(),
                transaction.getTransactionDate(),
                transaction.getSourceAccount() != null
                        ? transaction.getSourceAccount().getId()
                        : null,
                transaction.getDestinationAccount() != null
                        ? transaction.getDestinationAccount().getId()
                        : null,
                transaction.getAccount().getId(),
                transaction.getReferenceId(),
                transaction.getStatus(),
                transaction.getDescription()
        );
    }
}