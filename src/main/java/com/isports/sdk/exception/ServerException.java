package com.isports.sdk.exception;

/**
 * Raised when the API server returns a 5xx error.
 */
public class ServerException extends ISportsException {
    public ServerException(String message) {
        super(message);
    }

    public ServerException(String message, Integer httpStatusCode) {
        super(message, httpStatusCode, null);
    }
}
