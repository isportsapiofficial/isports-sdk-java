package com.isports.sdk.basketball;

import com.isports.sdk.model.ApiResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * Basketball Statistics APIs - standings, match stats, analysis.
 */
public class BasketballStats {
    private final Object httpClient;

    BasketballStats(Object httpClient) {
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

    /** Get league standings. */
    public ApiResponse standing(String leagueId) {
        Map<String, Object> params = new HashMap<>();
        if (leagueId != null) params.put("leagueId", leagueId);
        return request("standing", params);
    }

    /** Get cup ranking data. */
    public ApiResponse cupStanding(String cupId) {
        Map<String, Object> params = new HashMap<>();
        if (cupId != null) params.put("cupId", cupId);
        return request("cup/standing", params);
    }

    /** Get match technical statistics (default: matches within 24h). */
    public ApiResponse stats(String matchId, String date) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        if (date != null) params.put("date", date);
        return request("stats", params);
    }

    /** Get single-quarter statistics for basketball matches (NBA and similar). */
    public ApiResponse quartersStats(String matchId) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        return request("quarters/stats", params);
    }

    /** Get match analysis data (past 7 days + next 7 days). */
    public ApiResponse analysis() {
        return request("analysis");
    }

    /** Get detailed match information. */
    public ApiResponse matchDetail(String matchId) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        return request("match/detail", params);
    }

    /** Get player technical statistics for a match. */
    public ApiResponse playerstatsMatch(String matchId) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        return request("playerstats/match", params);
    }

    /** Get list of matches with player technical statistics. */
    public ApiResponse playerstatsMatchList() {
        return request("playerstats/match/list");
    }

    /** Get list of leagues with player seasonal technical statistics. */
    public ApiResponse playerstatsLeagueList() {
        return request("playerstats/league/list");
    }
}
