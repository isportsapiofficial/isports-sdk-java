package com.isports.sdk.basketball;

import com.isports.sdk.model.ApiResponse;

import java.util.HashMap;
import java.util.Map;

/**
 * Basketball Odds APIs - pre-match, in-play, and historical odds.
 * <p>Note: Basketball odds differ from football. Basketball does not support
 * 1X2, corners, BTTS, or half-time/full-time markets.
 */
public class BasketballOdds {
    private final Object httpClient;

    BasketballOdds(Object httpClient) {
        this.httpClient = httpClient;
    }

    private ApiResponse request(String endpoint, String matchId, String leagueId) {
        Map<String, Object> params = new HashMap<>();
        if (matchId != null) params.put("matchId", matchId);
        if (leagueId != null) params.put("leagueId", leagueId);
        Map<String, Object> finalParams = params.isEmpty() ? null : params;
        if (httpClient instanceof com.isports.sdk.http.HttpClient) {
            return ((com.isports.sdk.http.HttpClient) httpClient).request("basketball", endpoint, finalParams);
        } else if (httpClient instanceof com.isports.sdk.http.AsyncHttpClient) {
            return ((com.isports.sdk.http.AsyncHttpClient) httpClient).request("basketball", endpoint, finalParams).join();
        } else {
            throw new IllegalStateException("Unknown client type");
        }
    }

    // Asian Handicap (spread)
    public ApiResponse asia(String matchId, String leagueId) { return request("odds/asia", matchId, leagueId); }
    public ApiResponse asiaPre(String matchId, String leagueId) { return request("odds/asia/pre", matchId, leagueId); }
    public ApiResponse asiaInplay(String matchId, String leagueId) { return request("odds/asia/inplay", matchId, leagueId); }

    // Over/Under (totals)
    public ApiResponse ou(String matchId, String leagueId) { return request("odds/ou", matchId, leagueId); }
    public ApiResponse ouPre(String matchId, String leagueId) { return request("odds/ou/pre", matchId, leagueId); }
    public ApiResponse ouInplay(String matchId, String leagueId) { return request("odds/ou/inplay", matchId, leagueId); }

    // European Odds (moneyline)
    public ApiResponse euro(String matchId, String leagueId) { return request("odds/euro", matchId, leagueId); }
    public ApiResponse euroPre(String matchId, String leagueId) { return request("odds/euro/pre", matchId, leagueId); }
    public ApiResponse euroInplay(String matchId, String leagueId) { return request("odds/euro/inplay", matchId, leagueId); }
    public ApiResponse euroHistory(String matchId, String leagueId) { return request("odds/euro/history", matchId, leagueId); }

    // Other Odds
    public ApiResponse other(String matchId, String leagueId) { return request("odds/other", matchId, leagueId); }
    public ApiResponse otherPre(String matchId, String leagueId) { return request("odds/other/pre", matchId, leagueId); }
    public ApiResponse otherInplay(String matchId, String leagueId) { return request("odds/other/inplay", matchId, leagueId); }

    // In-play Odds (main market: handicap, overUnder)
    public ApiResponse inplay(String matchId, String leagueId) { return request("odds/inplay", matchId, leagueId); }
}
