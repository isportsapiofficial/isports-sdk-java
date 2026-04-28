package com.isports.sdk.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Generic API response wrapper from iSports API.
 *
 * <p>All endpoints return this structure:
 * <ul>
 *   <li>{@code code}: 0 for success, non-zero for error</li>
 *   <li>{@code message}: Human-readable status or error message</li>
 *   <li>{@code data}: The actual payload (structure varies by endpoint)</li>
 * </ul>
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiResponse {
    @JsonProperty("code")
    private int code;

    @JsonProperty("message")
    private String message;

    @JsonProperty("data")
    private Object data;

    public ApiResponse() {}

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    /** Returns true if the API reported success (code == 0). */
    public boolean isSuccess() {
        return code == 0;
    }

    @Override
    public String toString() {
        return "ApiResponse{code=" + code + ", message='" + message + "'}";
    }
}
