package org.indivaragroup.jdt17.rest.api.dto;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record AccountResponse (
        UUID id,
        String accountNumber,
        BigDecimal balance,
        UUID customerId,
        Boolean isActive,
        LocalDateTime updatedAt,
        LocalDateTime createdAt
){
}
