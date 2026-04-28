package com.isports.sdk.basketball;

/**
 * Basketball API aggregate - provides access to all basketball endpoints.
 *
 * <p>Sub-clients:
 * <ul>
 *   <li>{@link #liveData()} - Live scores, schedules</li>
 *   <li>{@link #profile()} - League, team, player info</li>
 *   <li>{@link #stats()} - Standings, match stats, analysis</li>
 *   <li>{@link #odds()} - Pre-match, in-play odds</li>
 *   <li>{@link #common()} - Utility endpoints</li>
 * </ul>
 */
public class BasketballApi {
    private final BasketballLiveData liveData;
    private final BasketballProfile profile;
    private final BasketballStats stats;
    private final BasketballOdds odds;
    private final BasketballCommon common;

    public BasketballApi(Object httpClient) {
        this.liveData = new BasketballLiveData(httpClient);
        this.profile = new BasketballProfile(httpClient);
        this.stats = new BasketballStats(httpClient);
        this.odds = new BasketballOdds(httpClient);
        this.common = new BasketballCommon(httpClient);
    }

    public BasketballLiveData liveData() { return liveData; }
    public BasketballProfile profile() { return profile; }
    public BasketballStats stats() { return stats; }
    public BasketballOdds odds() { return odds; }
    public BasketballCommon common() { return common; }
}
