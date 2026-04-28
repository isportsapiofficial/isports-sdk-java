package com.isports.sdk.exception;

/**
 * Raised when a network-level error occurs (timeout, DNS, etc.).
 */
public class NetworkException extends ISportsException {
    public NetworkException(String message, Throwable cause) {
        super(message, cause);
    }
}
