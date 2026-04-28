package com.isports.sdk.basketball;

import com.isports.sdk.model.ApiResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * Basketball Live Data APIs - real-time match information.
 */
public class BasketballLiveData {
    private final Object httpClient;

    BasketballLiveData(Object httpClient) {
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

    /** Get today's basketball livescores (GMT+0 00:00-23:59). */
    public ApiResponse livescore() {
        return request("livescore");
    }

    /** Get livescore changes updated in the last 15 seconds. */
    public ApiResponse livescoreChanges() {
        return request("livescore/change");
    }

    /** Get basketball schedule and results. */
    public ApiResponse schedule(String date, String leagueId, String matchId) {
        Map<String, Object> params = new HashMap<>();
        if (date != null) params.put("date", date);
        if (leagueId != null) params.put("leagueId", leagueId);
        if (matchId != null) params.put("matchId", matchId);
        return request("schedule", params);
    }

    /** Get detailed schedule information. */
    public ApiResponse scheduleDetail(String date, String leagueId, String matchId) {
        Map<String, Object> params = new HashMap<>();
        if (date != null) params.put("date", date);
        if (leagueId != null) params.put("leagueId", leagueId);
        if (matchId != null) params.put("matchId", matchId);
        return request("schedule/detail", params);
    }

    /** Get basketball match lineups and injuries (last 24h + future 48h). */
    public ApiResponse lineup(String matchId) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        return request("lineup", params);
    }

    /** Get match list of live text (today and past 8 hours, NBA/WNBA only). */
    public ApiResponse liveTextMatchList() {
        return request("live_text/match/list");
    }

    /** Get live text content of the specified match ID (NBA/WNBA only). */
    public ApiResponse liveText(String matchId) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        return request("live_text", params);
    }

    /** Get NBA transfer record. day=n returns data within n days. */
    public ApiResponse transfer(Integer day) {
        Map<String, Object> params = new HashMap<>();
        if (day != null) params.put("day", day);
        return request("transfer", params);
    }
}
