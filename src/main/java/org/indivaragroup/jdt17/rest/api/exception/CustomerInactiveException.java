package org.indivaragroup.jdt17.rest.api.exception;

import java.util.UUID;

public class CustomerInactiveException extends RuntimeException {
    public CustomerInactiveException(UUID customerId) {
        super("Customer already inactive with id " + customerId);
    }
}
