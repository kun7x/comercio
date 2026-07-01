package com.example.comercio.exception;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
public class ValidationErrorResponse extends ApiError {

    private final Map<String, String> validationErrors;

    public ValidationErrorResponse(
            LocalDateTime timestamp,
            Integer status,
            String error,
            String message,
            String path,
            Map<String, String> validationErrors
    ) {
        super(timestamp, status, error, message, path);
        this.validationErrors = validationErrors;
    }

}