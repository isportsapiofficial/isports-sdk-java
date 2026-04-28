package com.isports.sdk.football;

import com.isports.sdk.model.ApiResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * Football Statistics APIs - standings, player stats, analysis.
 */
public class FootballStats {
    private final Object httpClient;

    FootballStats(Object httpClient) {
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

    /** Get league standings. Without param, returns leagues updated in last 24h. */
    public ApiResponse standing(String leagueId) {
        Map<String, Object> params = new HashMap<>();
        if (leagueId != null) params.put("leagueId", leagueId);
        return request("standing", params);
    }

    /** Get cup group stage standings. */
    public ApiResponse cupStanding(String cupId) {
        Map<String, Object> params = new HashMap<>();
        if (cupId != null) params.put("cupId", cupId);
        return request("cup/standing", params);
    }

    /** Get list of subleagues with ranking data. */
    public ApiResponse standingSubleague() {
        return request("standing/subleague");
    }

    /** Get top scorers for a league/cup. */
    public ApiResponse topscorer(String leagueId) {
        Map<String, Object> params = new HashMap<>();
        if (leagueId != null) params.put("leagueId", leagueId);
        return request("topscorer", params);
    }

    /** Get match analysis data (past 24h + next 7 days). */
    public ApiResponse analysis() {
        return request("analysis");
    }

    /** Get FIFA ranking (national teams men's/women's and club world rankings). */
    public ApiResponse fifaRanking() {
        return request("fifa_ranking");
    }

    /** Get list of matches with player technical statistics within 24h. */
    public ApiResponse playerstatsMatchList() {
        return request("playerstats/match/list");
    }

    /** Get player technical statistics for a specific match. */
    public ApiResponse playerstatsMatch(String matchId) {
        return request("playerstats/match", Map.of("matchId", matchId));
    }

    /** Get list of leagues with player seasonal technical statistics. */
    public ApiResponse playerstatsLeagueList() {
        return request("playerstats/league/list");
    }

    /** Get player seasonal technical statistics for a league. */
    public ApiResponse playerstatsLeague(String leagueId) {
        return request("playerstats/league", Map.of("leagueId", leagueId));
    }
}
