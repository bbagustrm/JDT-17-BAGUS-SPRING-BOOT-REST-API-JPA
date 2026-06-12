package org.indivaragroup.jdt17.rest.api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransferResponse(

        String referenceId,

        UUID sourceAccountId,

        UUID destinationAccountId,

        BigDecimal amount,

        BigDecimal adminFee,

        BigDecimal totalDebit,

        LocalDateTime transactionDate

) {
}