package com.isports.sdk.football;

import com.isports.sdk.model.ApiResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * Football Profile APIs - league, team, player information.
 */
public class FootballProfile {
    private final Object httpClient;

    FootballProfile(Object httpClient) {
        this.httpClient = httpClient;
    }

    private ApiResponse request(String endpoint) {
        return request(endpoint, null);
    }

    private ApiResponse request(String endpoint, Map<String, Object> params) {
        if (params != null && params.isEmpty()) params = null;
        if (httpClient instanceof com.isports.sdk.http.HttpClient) {
            return ((com.isports.sdk.http.HttpClient) httpClient).request("football", endpoint, params);
        } else if (httpClient instanceof com.isports.sdk.http.AsyncHttpClient) {
            return ((com.isports.sdk.http.AsyncHttpClient) httpClient).request("football", endpoint, params).join();
        } else {
            throw new IllegalStateException("Unknown client type");
        }
    }

    /** Get complete information of all leagues and cups (2000+). */
    public ApiResponse leagueCup() {
        return request("profile/league/cup");
    }

    /** Get subleague profile (different stages and sub-leagues of the league). */
    public ApiResponse subleague() {
        return request("profile/subleague");
    }

    /** Get cup stage profile (qualifying, knockout and other stages). */
    public ApiResponse cupStage() {
        return request("profile/cup/stage");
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

    /** Get player information. At least one of teamId, day, or playerId is required. */
    public ApiResponse player(String teamId, String day, String playerId) {
        Map<String, Object> params = new HashMap<>();
        if (teamId != null) params.put("teamId", teamId);
        if (day != null) params.put("day", day);
        if (playerId != null) params.put("playerId", playerId);
        return request("profile/player", params);
    }

    /** Search players by name. */
    public ApiResponse playerSearch(String name) {
        return request("profile/player/search", Map.of("name", name));
    }

    /** Get referee data for matches in the past 24 hours to future. */
    public ApiResponse referee() {
        return request("profile/referee");
    }

    /** Get stadium information. */
    public ApiResponse stadium() {
        return request("profile/stadium");
    }

    /** Get coach information. */
    public ApiResponse coach() {
        return request("profile/coach");
    }

    /** Get teamlist with player profile. Returns all team IDs with player profile. */
    public ApiResponse teamlistWithPlayer() {
        return request("profile/teamlist/player");
    }

    /** Get transfer information for Big Five Leagues. day=n returns data within n days. */
    public ApiResponse transfer(Integer day) {
        Map<String, Object> params = new HashMap<>();
        if (day != null) params.put("day", day);
        return request("transfer", params);
    }
}
