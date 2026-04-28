/**
 * iSports API Java SDK
 *
 * A comprehensive Java SDK for the iSports API, providing access to
 * football and basketball sports data.
 *
 * Reference: https://www.isportsapi.com/en/docs.html
 */
package com.isports.sdk;

/**
 * Main synchronous client for the iSports API.
 *
 * <p>Usage:
 * <pre>{@code
 * ISportsClient client = new ISportsClient("your_api_key");
 *
 * // Get today's football livescores
 * ApiResponse scores = client.football().liveData().livescoreToday();
 *
 * // Get basketball schedule
 * ApiResponse schedule = client.basketball().liveData().schedule("2024-01-15", null, null);
 * }</pre>
 */
public class ISportsClient {
    private final String apiKey;
    private final int timeout;
    private final com.isports.sdk.http.HttpClient httpClient;
    private final com.isports.sdk.football.FootballApi football;
    private final com.isports.sdk.basketball.BasketballApi basketball;

    /**
     * Create a new synchronous client.
     *
     * @param apiKey Your iSports API key
     */
    public ISportsClient(String apiKey) {
        this(apiKey, 30);
    }

    /**
     * Create a new synchronous client with custom timeout.
     *
     * @param apiKey  Your iSports API key
     * @param timeout Request timeout in seconds
     */
    public ISportsClient(String apiKey, int timeout) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalArgumentException("apiKey must not be null or blank");
        }
        this.apiKey = apiKey;
        this.timeout = timeout;
        this.httpClient = new com.isports.sdk.http.HttpClient(apiKey, timeout);
        this.football = new com.isports.sdk.football.FootballApi(httpClient);
        this.basketball = new com.isports.sdk.basketball.BasketballApi(httpClient);
    }

    /** Access Football API endpoints. */
    public com.isports.sdk.football.FootballApi football() {
        return football;
    }

    /** Access Basketball API endpoints. */
    public com.isports.sdk.basketball.BasketballApi basketball() {
        return basketball;
    }
}
