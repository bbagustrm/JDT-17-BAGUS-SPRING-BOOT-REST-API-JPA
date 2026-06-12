package org.indivaragroup.jdt17.rest.api.dto;

import org.indivaragroup.jdt17.rest.api.entity.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransactionSummaryResponse(

        UUID id,

        TransactionType type,

        BigDecimal amount,

        LocalDateTime transactionDate,

        String referenceId

) {
}