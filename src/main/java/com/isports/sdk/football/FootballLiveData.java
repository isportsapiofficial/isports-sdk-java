package com.isports.sdk.football;

import com.isports.sdk.model.ApiResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * Football Live Data APIs - real-time match information.
 */
public class FootballLiveData {
    private final Object httpClient;

    FootballLiveData(Object httpClient) {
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

    /** Get all football livescores (similar to livescoreToday). */
    public ApiResponse livescore() {
        return request("livescore");
    }

    /** Get today's football livescores (GMT+0 00:00-23:59). */
    public ApiResponse livescoreToday() {
        return request("livescore/today");
    }

    /** Get livescore changes updated in the last 20 seconds. */
    public ApiResponse livescoreChanges() {
        return request("livescore/change");
    }

    /** Get schedule and results. */
    public ApiResponse schedule(String date, String leagueId, String matchId, String season, String subLeagueId, String stageId) {
        Map<String, Object> params = new HashMap<>();
        if (date != null) params.put("date", date);
        if (leagueId != null) params.put("leagueId", leagueId);
        if (matchId != null) params.put("matchId", matchId);
        if (season != null) params.put("season", season);
        if (subLeagueId != null) params.put("subLeagueId", subLeagueId);
        if (stageId != null) params.put("stageId", stageId);
        return request("schedule", params);
    }

    /** Get schedule and results with basic information. */
    public ApiResponse scheduleBasic(String date, String leagueId, String matchId, String season, String subLeagueId, String stageId) {
        Map<String, Object> params = new HashMap<>();
        if (date != null) params.put("date", date);
        if (leagueId != null) params.put("leagueId", leagueId);
        if (matchId != null) params.put("matchId", matchId);
        if (season != null) params.put("season", season);
        if (subLeagueId != null) params.put("subLeagueId", subLeagueId);
        if (stageId != null) params.put("stageId", stageId);
        return request("schedule/basic", params);
    }

    /** Get detailed schedule and results. */
    public ApiResponse scheduleResult(String date, String leagueId, String matchId, String season, String subLeagueId, String stageId) {
        Map<String, Object> params = new HashMap<>();
        if (date != null) params.put("date", date);
        if (leagueId != null) params.put("leagueId", leagueId);
        if (matchId != null) params.put("matchId", matchId);
        if (season != null) params.put("season", season);
        if (subLeagueId != null) params.put("subLeagueId", subLeagueId);
        if (stageId != null) params.put("stageId", stageId);
        return request("schedule/result", params);
    }

    /** Get detailed schedule information. */
    public ApiResponse scheduleDetail(String date, String leagueId, String matchId, String season, String subLeagueId, String stageId) {
        Map<String, Object> params = new HashMap<>();
        if (date != null) params.put("date", date);
        if (leagueId != null) params.put("leagueId", leagueId);
        if (matchId != null) params.put("matchId", matchId);
        if (season != null) params.put("season", season);
        if (subLeagueId != null) params.put("subLeagueId", subLeagueId);
        if (stageId != null) params.put("stageId", stageId);
        return request("schedule/detail", params);
    }

    /** Get schedule changes updated within 1 hour. */
    public ApiResponse scheduleChanges() {
        return request("schedule/change");
    }

    /** Get instant match events (goals, cards, substitutions, etc.). */
    public ApiResponse events(String matchId) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        return request("events", params);
    }

    /** Get match lineups (starting XI, substitutes, injuries). */
    public ApiResponse lineup(String matchId) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        return request("lineup", params);
    }

    /** Get injury and suspension list (past 8 hours + next 3 days). */
    public ApiResponse injury() {
        return request("injury");
    }

    /** Get match list of live text (today and past 8 hours). */
    public ApiResponse liveTextMatchList() {
        return request("live_text/match/list");
    }

    /** Get live text commentary for matches. */
    public ApiResponse liveText(String matchId) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        return request("live_text", params);
    }

    /** Get instant technical statistics of matches for the current day. */
    public ApiResponse stats() {
        return request("stats");
    }

    /** Get instant corner event and technical statistics of matches. */
    public ApiResponse corner() {
        return request("corner");
    }

    /** Get detailed shooting data (shot result, scenario, type, goal zone). */
    public ApiResponse shooting() {
        return request("shooting");
    }

    /** Get pre-match analysis and post-match summary. */
    public ApiResponse matchInsights() {
        return request("match/insights");
    }

    /** Get match GIF animations. */
    public ApiResponse livegif() {
        return request("livegif");
    }

    /** Get match animation data. */
    public ApiResponse animation() {
        return request("animation");
    }
}
