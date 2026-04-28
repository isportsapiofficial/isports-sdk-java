package com.isports.sdk.exception;

/**
 * Base exception for all iSports SDK errors.
 */
public class ISportsException extends RuntimeException {
    private final Integer httpStatusCode;
    private final String apiCode;

    public ISportsException(String message) {
        super(message);
        this.httpStatusCode = null;
        this.apiCode = null;
    }

    public ISportsException(String message, Throwable cause) {
        super(message, cause);
        this.httpStatusCode = null;
        this.apiCode = null;
    }

    public ISportsException(String message, Integer httpStatusCode, String apiCode) {
        super(message);
        this.httpStatusCode = httpStatusCode;
        this.apiCode = apiCode;
    }

    public Integer getHttpStatusCode() {
        return httpStatusCode;
    }

    public String getApiCode() {
        return apiCode;
    }
}
