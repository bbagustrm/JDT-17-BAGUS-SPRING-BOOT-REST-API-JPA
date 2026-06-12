package org.indivaragroup.jdt17.rest.api.exception;

public class DuplicatePhoneException extends RuntimeException {
    public DuplicatePhoneException(String phone) {
        super("Phone already exists: " + phone);
    }
}
