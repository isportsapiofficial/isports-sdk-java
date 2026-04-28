package com.isports.sdk.football;

/**
 * Football API aggregate - provides access to all football endpoints.
 *
 * <p>Sub-clients:
 * <ul>
 *   <li>{@link #liveData()} - Live scores, schedules, events</li>
 *   <li>{@link #profile()} - League, team, player info</li>
 *   <li>{@link #stats()} - Standings, player stats, analysis</li>
 *   <li>{@link #odds()} - Pre-match, in-play, historical odds</li>
 *   <li>{@link #common()} - Utility endpoints</li>
 * </ul>
 */
public class FootballApi {
    private final FootballLiveData liveData;
    private final FootballProfile profile;
    private final FootballStats stats;
    private final FootballOdds odds;
    private final FootballCommon common;

    public FootballApi(Object httpClient) {
        this.liveData = new FootballLiveData(httpClient);
        this.profile = new FootballProfile(httpClient);
        this.stats = new FootballStats(httpClient);
        this.odds = new FootballOdds(httpClient);
        this.common = new FootballCommon(httpClient);
    }

    public FootballLiveData liveData() { return liveData; }
    public FootballProfile profile() { return profile; }
    public FootballStats stats() { return stats; }
    public FootballOdds odds() { return odds; }
    public FootballCommon common() { return common; }
}
