package org.indivaragroup.jdt17.rest.api.util;

import org.indivaragroup.jdt17.rest.api.dto.RestApiResponse;
import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.util.Map;

public final class RestApiResponseUtil {

    private RestApiResponseUtil() {
    }

    public static <T> RestApiResponse<T> success(
            HttpStatus status,
            String message,
            T result
    ) {

        return RestApiResponse.<T>builder()
                .restApiResponseHttpCode(status.value())
                .restApiResponseMessage(message)
                .restApiResponseResult(result)
                .build();
    }

    public static RestApiResponse<Object> error(
            HttpStatus status,
            String message,
            Map<String, Serializable> errors
    ) {

        return RestApiResponse.builder()
                .restApiResponseHttpCode(status.value())
                .restApiResponseMessage(message)
                .restApiResponseError(errors)
                .build();
    }

    public static RestApiResponse<Object> error(
            HttpStatus status,
            String message
    ) {

        return RestApiResponse.builder()
                .restApiResponseHttpCode(status.value())
                .restApiResponseMessage(message)
                .build();
    }
}