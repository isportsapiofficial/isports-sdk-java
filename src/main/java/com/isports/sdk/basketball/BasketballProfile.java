package com.isports.sdk.basketball;

import com.isports.sdk.model.ApiResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * Basketball Profile APIs - league, team, player information.
 */
public class BasketballProfile {
    private final Object httpClient;

    BasketballProfile(Object httpClient) {
        this.httpClient = httpClient;
    }

    private ApiResponse request(String endpoint) {
        return request(endpoint, null);
    }

    private ApiResponse request(String endpoint, Map<String, Object> params) {
        if (params != null && params.isEmpty()) params = null;
        if (httpClient instanceof com.isports.sdk.http.HttpClient) {
            return ((com.isports.sdk.http.HttpClient) httpClient).request("basketball", endpoint, params);
        } else if (httpClient instanceof com.isports.sdk.http.AsyncHttpClient) {
            return ((com.isports.sdk.http.AsyncHttpClient) httpClient).request("basketball", endpoint, params).join();
        } else {
            throw new IllegalStateException("Unknown client type");
        }
    }

    /** Get team information. Returns all teams by default. */
    public ApiResponse team(String teamId) {
        Map<String, Object> params = new HashMap<>();
        if (teamId != null) params.put("teamId", teamId);
        return request("profile/team", params);
    }

    /** Search teams by name. */
    public ApiResponse teamSearch(String name) {
        return request("profile/team/search", Map.of("name", name));
    }

    /** Get player information. Returns all players by default. */
    public ApiResponse player(String playerId) {
        Map<String, Object> params = new HashMap<>();
        if (playerId != null) params.put("playerId", playerId);
        return request("profile/player", params);
    }

    /** Search players by name. */
    public ApiResponse playerSearch(String name) {
        return request("profile/player/search", Map.of("name", name));
    }

    /** Get complete information of all basketball leagues and cups. */
    public ApiResponse leagueCup() {
        return request("profile/league/cup");
    }

    /** Get stage type information for different cups. */
    public ApiResponse cupStage() {
        return request("profile/cup/stage");
    }

    /** Get playoff-type information of different leagues. */
    public ApiResponse playoffsStage() {
        return request("profile/playoffs/stage");
    }
}
