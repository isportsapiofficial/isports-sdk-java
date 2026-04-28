package com.isports.sdk;

import java.util.concurrent.CompletableFuture;

import com.isports.sdk.http.AsyncHttpClient;

/**
 * Asynchronous client for the iSports API.
 *
 * <p>Usage:
 * <pre>{@code
 * ISportsAsyncClient client = new ISportsAsyncClient("your_api_key");
 *
 * // Get today's football livescores asynchronously
 * client.football().liveData().livescoreToday()
 *     .thenAccept(response -> System.out.println(response));
 *
 * // Or use with try-with-resources
 * try (ISportsAsyncClient c = new ISportsAsyncClient("key")) {
 *     CompletableFuture.allOf(
 *         c.football().liveData().livescoreToday(),
 *         c.basketball().liveData().livescore()
 *     ).join();
 * }
 * }</pre>
 */
public class ISportsAsyncClient implements AutoCloseable {
    private final String apiKey;
    private final int timeout;
    private final AsyncHttpClient httpClient;
    private final com.isports.sdk.football.FootballApi football;
    private final com.isports.sdk.basketball.BasketballApi basketball;

    public ISportsAsyncClient(String apiKey) {
        this(apiKey, 30);
    }

    public ISportsAsyncClient(String apiKey, int timeout) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalArgumentException("apiKey must not be null or blank");
        }
        this.apiKey = apiKey;
        this.timeout = timeout;
        this.httpClient = new AsyncHttpClient(apiKey, timeout);
        this.football = new com.isports.sdk.football.FootballApi(httpClient);
        this.basketball = new com.isports.sdk.basketball.BasketballApi(httpClient);
    }

    public com.isports.sdk.football.FootballApi football() {
        return football;
    }

    public com.isports.sdk.basketball.BasketballApi basketball() {
        return basketball;
    }

    @Override
    public void close() {
        httpClient.close();
    }
}
