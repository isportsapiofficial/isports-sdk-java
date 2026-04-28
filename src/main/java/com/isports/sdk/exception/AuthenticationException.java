package com.isports.sdk.exception;

/**
 * Raised when API authentication fails (invalid/expired key).
 */
public class AuthenticationException extends ISportsException {
    public AuthenticationException(String message) {
        super(message);
    }

    public AuthenticationException(String message, Integer httpStatusCode, String apiCode) {
        super(message, httpStatusCode, apiCode);
    }
}
