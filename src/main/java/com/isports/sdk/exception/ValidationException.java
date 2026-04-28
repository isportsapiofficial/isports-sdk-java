package com.isports.sdk.exception;

/**
 * Raised when request parameters are invalid or missing.
 */
public class ValidationException extends ISportsException {
    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(String message, Integer httpStatusCode) {
        super(message, httpStatusCode, null);
    }
}
