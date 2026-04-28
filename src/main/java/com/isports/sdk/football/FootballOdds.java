package com.isports.sdk.football;

import com.isports.sdk.model.ApiResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * Football Odds APIs - pre-match, in-play, and historical odds.
 */
public class FootballOdds {
    private final Object httpClient;

    FootballOdds(Object httpClient) {
        this.httpClient = httpClient;
    }

    private ApiResponse request(String endpoint, String matchId, String leagueId) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        if (leagueId != null) params.put("leagueId", leagueId);
        Map<String, Object> finalParams = params.isEmpty() ? null : params;
        if (httpClient instanceof com.isports.sdk.http.HttpClient) {
            return ((com.isports.sdk.http.HttpClient) httpClient).request("football", endpoint, finalParams);
        } else if (httpClient instanceof com.isports.sdk.http.AsyncHttpClient) {
            return ((com.isports.sdk.http.AsyncHttpClient) httpClient).request("football", endpoint, finalParams).join();
        } else {
            throw new IllegalStateException("Unknown client type");
        }
    }

    // Asian Handicap
    public ApiResponse asia(String matchId, String leagueId) { return request("odds/asia", matchId, leagueId); }
    public ApiResponse asiaPre(String matchId, String leagueId) { return request("odds/asia/pre", matchId, leagueId); }
    public ApiResponse asiaInplay(String matchId, String leagueId) { return request("odds/asia/inplay", matchId, leagueId); }

    // 1X2
    public ApiResponse x12(String matchId, String leagueId) { return request("odds/1x2", matchId, leagueId); }
    public ApiResponse x12Pre(String matchId, String leagueId) { return request("odds/1x2/pre", matchId, leagueId); }
    public ApiResponse x12Inplay(String matchId, String leagueId) { return request("odds/1x2/inplay", matchId, leagueId); }

    // Over/Under
    public ApiResponse ou(String matchId, String leagueId) { return request("odds/ou", matchId, leagueId); }
    public ApiResponse ouPre(String matchId, String leagueId) { return request("odds/ou/pre", matchId, leagueId); }
    public ApiResponse ouInplay(String matchId, String leagueId) { return request("odds/ou/inplay", matchId, leagueId); }

    // Historical Odds
    public ApiResponse history(String matchId, String leagueId) { return request("odds/history", matchId, leagueId); }

    // European Odds (Odds Pro)
    public ApiResponse euro(String matchId, String leagueId) { return request("odds/euro", matchId, leagueId); }
    public ApiResponse euroPre(String matchId, String leagueId) { return request("odds/euro/pre", matchId, leagueId); }
    public ApiResponse euroInplay(String matchId, String leagueId) { return request("odds/euro/inplay", matchId, leagueId); }
    public ApiResponse euroHistory(String matchId, String leagueId) { return request("odds/euro/history", matchId, leagueId); }

    // Other Odds
    public ApiResponse other(String matchId, String leagueId) { return request("odds/other", matchId, leagueId); }
    public ApiResponse otherPre(String matchId, String leagueId) { return request("odds/other/pre", matchId, leagueId); }
    public ApiResponse otherInplay(String matchId, String leagueId) { return request("odds/other/inplay", matchId, leagueId); }

    // Probability Odds
    public ApiResponse prob(String matchId, String leagueId) { return request("odds/prob", matchId, leagueId); }
    public ApiResponse probPre(String matchId, String leagueId) { return request("odds/prob/pre", matchId, leagueId); }
    public ApiResponse probInplay(String matchId, String leagueId) { return request("odds/prob/inplay", matchId, leagueId); }

    // Both Teams To Score (BTTS)
    public ApiResponse btts(String matchId, String leagueId) { return request("odds/btts", matchId, leagueId); }
    public ApiResponse bttsPre(String matchId, String leagueId) { return request("odds/btts/pre", matchId, leagueId); }
    public ApiResponse bttsInplay(String matchId, String leagueId) { return request("odds/btts/inplay", matchId, leagueId); }

    // Half Time / Full Time
    public ApiResponse htFt(String matchId, String leagueId) { return request("odds/ht/ft", matchId, leagueId); }
    public ApiResponse htFtPre(String matchId, String leagueId) { return request("odds/ht/ft/pre", matchId, leagueId); }

    // Corners
    public ApiResponse corners(String matchId, String leagueId) { return request("odds/corners", matchId, leagueId); }
    public ApiResponse cornersPre(String matchId, String leagueId) { return request("odds/corners/pre", matchId, leagueId); }
    public ApiResponse cornersInplay(String matchId, String leagueId) { return request("odds/corners/inplay", matchId, leagueId); }
}
