package org.indivaragroup.jdt17.rest.api.exception;

import lombok.extern.slf4j.Slf4j;
import org.indivaragroup.jdt17.rest.api.dto.RestApiResponse;
import org.indivaragroup.jdt17.rest.api.util.RestApiResponseUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<RestApiResponse<Object>> handleCustomerNotFound(
            CustomerNotFoundException e) {

        log.warn("Customer not found: {}", e.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(
                        RestApiResponseUtil.error(
                                HttpStatus.NOT_FOUND,
                                e.getMessage()
                        )
                );
    }

    @ExceptionHandler(CustomerInactiveException.class)
    public ResponseEntity<RestApiResponse<Object>> handleInactive(
            CustomerInactiveException e) {

        log.warn("Customer inactive: {}", e.getMessage());

        return ResponseEntity
                .badRequest()
                .body(
                        RestApiResponseUtil.error(
                                HttpStatus.BAD_REQUEST,
                                e.getMessage()
                        )
                );
    }

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<RestApiResponse<Object>> handleDuplicateEmail(
            DuplicateEmailException e) {

        log.warn("Duplicate email: {}", e.getMessage());

        return ResponseEntity
                .badRequest()
                .body(
                        RestApiResponseUtil.error(
                                HttpStatus.BAD_REQUEST,
                                e.getMessage()
                        )
                );
    }

    @ExceptionHandler(DuplicatePhoneException.class)
    public ResponseEntity<RestApiResponse<Object>> handleDuplicatePhone(
            DuplicatePhoneException e) {

        log.warn("Duplicate phone: {}", e.getMessage());

        return ResponseEntity
                .badRequest()
                .body(
                        RestApiResponseUtil.error(
                                HttpStatus.BAD_REQUEST,
                                e.getMessage()
                        )
                );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RestApiResponse<Object>> handleValidation(
            MethodArgumentNotValidException e) {

        log.warn("Validation failed");

        Map<String, Serializable> errors = new HashMap<>();

        e.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(
                                error.getField(),
                                error.getDefaultMessage()
                        )
                );

        return ResponseEntity
                .badRequest()
                .body(
                        RestApiResponseUtil.error(
                                HttpStatus.BAD_REQUEST,
                                "Validation Failed",
                                errors
                        )
                );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<RestApiResponse<Object>> handleUnknown(
            Exception e) {

        log.error("Unexpected error", e);

        return ResponseEntity
                .internalServerError()
                .body(
                        RestApiResponseUtil.error(
                                HttpStatus.INTERNAL_SERVER_ERROR,
                                "Internal Server Error"
                        )
                );
    }
}