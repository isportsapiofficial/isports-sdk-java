package com.isports.sdk.exception;

/**
 * Raised when requested resource is not found.
 */
public class NotFoundException extends ISportsException {
    public NotFoundException(String message) {
        super(message);
    }

    public NotFoundException(String message, Integer httpStatusCode) {
        super(message, httpStatusCode, null);
    }
}
