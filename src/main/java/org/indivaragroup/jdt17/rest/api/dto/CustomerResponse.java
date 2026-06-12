package org.indivaragroup.jdt17.rest.api.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record CustomerResponse (
        UUID id,
        String name,
        String email,
        String phone,
        String address,
        Boolean isActive,
        LocalDateTime updatedAt,
        LocalDateTime createdAt
) {}
