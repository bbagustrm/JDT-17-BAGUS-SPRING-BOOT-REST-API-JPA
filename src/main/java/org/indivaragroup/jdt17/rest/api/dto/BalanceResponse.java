package org.indivaragroup.jdt17.rest.api.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record BalanceResponse(

        UUID accountId,
        String numberAccount,
        BigDecimal balance
) {
}
