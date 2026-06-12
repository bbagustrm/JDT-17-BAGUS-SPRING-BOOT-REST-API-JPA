package org.indivaragroup.jdt17.rest.api.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AccountCreateRequest (

        @NotNull
        UUID customerId

){ }
