package com.isports.sdk.http;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.isports.sdk.exception.AuthenticationException;
import com.isports.sdk.exception.NetworkException;
import com.isports.sdk.exception.NotFoundException;
import com.isports.sdk.exception.RateLimitException;
import com.isports.sdk.exception.ServerException;
import com.isports.sdk.exception.ValidationException;
import com.isports.sdk.model.ApiResponse;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Internal asynchronous HTTP client using OkHttp.
 */
public class AsyncHttpClient {
    private static final String BASE_URL = "http://api.isportsapi.com/sport";
    private static final String USER_AGENT = "isports-sdk-java/0.1.0";
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private final String apiKey;
    private final OkHttpClient okHttp;

    public AsyncHttpClient(String apiKey, int timeoutSeconds) {
        this.apiKey = apiKey;
        this.okHttp = new OkHttpClient.Builder()
                .connectTimeout(timeoutSeconds, TimeUnit.SECONDS)
                .readTimeout(timeoutSeconds, TimeUnit.SECONDS)
                .build();
    }

    public CompletableFuture<ApiResponse> request(String sport, String endpoint) {
        return request(sport, endpoint, null);
    }

    public CompletableFuture<ApiResponse> request(String sport, String endpoint, Map<String, Object> params) {
        String url = buildUrl(sport, endpoint, params);
        Request request = new Request.Builder()
                .url(url)
                .header("Accept", "application/json")
                .header("User-Agent", USER_AGENT)
                .get()
                .build();

        CompletableFuture<ApiResponse> future = new CompletableFuture<>();
        okHttp.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                future.completeExceptionally(new NetworkException("Network error: " + e.getMessage(), e));
            }

            @Override
            public void onResponse(Call call, Response response) {
                try {
                    future.complete(handleResponse(response));
                } catch (Exception e) {
                    future.completeExceptionally(e);
                } finally {
                    response.close();
                }
            }
        });
        return future;
    }

    public void close() {
        okHttp.dispatcher().executorService().shutdown();
        okHttp.connectionPool().evictAll();
    }

    private String buildUrl(String sport, String endpoint, Map<String, Object> params) {
        HttpUrl.Builder builder = HttpUrl.parse(BASE_URL).newBuilder()
                .addPathSegment(sport)
                .addPathSegments(endpoint)
                .addQueryParameter("api_key", apiKey);

        if (params != null) {
            for (Map.Entry<String, Object> entry : params.entrySet()) {
                if (entry.getValue() != null) {
                    builder.addQueryParameter(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
        return builder.build().toString();
    }

    private ApiResponse handleResponse(Response response) throws IOException {
        int statusCode = response.code();
        String body = response.body() != null ? response.body().string() : "";
        ApiResponse apiResponse;
        try {
            apiResponse = MAPPER.readValue(body, ApiResponse.class);
        } catch (Exception e) {
            apiResponse = new ApiResponse();
            apiResponse.setCode(-1);
            apiResponse.setMessage(body.isBlank() ? "HTTP " + statusCode : body.substring(0, Math.min(200, body.length())));
        }

        if (statusCode == 200 && apiResponse != null) {
            int code = apiResponse.getCode();
            String msg = apiResponse.getMessage();
            if (code == 0) {
                return apiResponse;
            }
            if (code == 2 || (msg != null && (msg.contains("Invalid") || msg.contains("illegal access")))) {
                throw new AuthenticationException(msg, statusCode, String.valueOf(code));
            }
            if (msg != null && msg.contains("Missing parameter")) {
                throw new ValidationException(msg, statusCode);
            }
            if (msg != null && msg.toLowerCase().contains("not found")) {
                throw new NotFoundException(msg, statusCode);
            }
            if (msg != null && msg.toLowerCase().contains("rate limit")) {
                throw new RateLimitException(msg, statusCode);
            }
            throw new com.isports.sdk.exception.ISportsException(msg, statusCode, String.valueOf(code));
        }

        switch (statusCode) {
            case 401:
                throw new AuthenticationException("Unauthorized: Invalid API key", statusCode, null);
            case 403:
                throw new AuthenticationException("Forbidden: Access denied", statusCode, null);
            case 404:
                throw new NotFoundException("Resource not found", statusCode);
            case 429:
                throw new RateLimitException("Rate limit exceeded", statusCode);
            case 422:
                throw new ValidationException("Invalid request parameters", statusCode);
            default:
                if (statusCode >= 500) {
                    throw new ServerException("Server error: " + statusCode, statusCode);
                }
        }

        return apiResponse;
    }
}
