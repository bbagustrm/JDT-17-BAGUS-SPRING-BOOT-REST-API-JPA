package org.indivaragroup.jdt17.rest.api.dto;

import org.indivaragroup.jdt17.rest.api.entity.TransactionStatus;
import org.indivaragroup.jdt17.rest.api.entity.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransactionResponse(

        UUID id,

        TransactionType type,

        BigDecimal amount,

        BigDecimal adminFee,

        BigDecimal netAmount,

        LocalDateTime transactionDate,

        UUID sourceAccountId,

        UUID destinationAccountId,

        UUID accountId,

        String referenceId,

        TransactionStatus status,

        String description

) {
}