package org.indivaragroup.jdt17.rest.api.repository;

import org.indivaragroup.jdt17.rest.api.entity.Transaction;
import org.indivaragroup.jdt17.rest.api.entity.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.UUID;

public interface TransactionRepository
        extends JpaRepository<Transaction, UUID> {

    Page<Transaction> findByAccountId(
            UUID accountId,
            Pageable pageable
    );

    Page<Transaction> findByAccountIdAndType(
            UUID accountId,
            TransactionType type,
            Pageable pageable
    );

    Page<Transaction> findByTransactionDateBetween(
            LocalDateTime startDate,
            LocalDateTime endDate,
            Pageable pageable
    );

    Page<Transaction> findByAccountIdAndTransactionDateBetween(
            UUID accountId,
            LocalDateTime startDate,
            LocalDateTime endDate,
            Pageable pageable
    );
}