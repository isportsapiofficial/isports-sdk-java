package com.isports.sdk.exception;

/**
 * Raised when API rate limit is exceeded.
 */
public class RateLimitException extends ISportsException {
    public RateLimitException(String message) {
        super(message);
    }

    public RateLimitException(String message, Integer httpStatusCode) {
        super(message, httpStatusCode, null);
    }
}
