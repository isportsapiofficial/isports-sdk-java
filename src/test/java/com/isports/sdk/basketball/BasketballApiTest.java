package com.isports.sdk.basketball;

import com.isports.sdk.http.HttpClient;
import com.isports.sdk.model.ApiResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for Basketball API endpoints.
 */
public class BasketballApiTest {

    @Mock
    private HttpClient httpClient;

    private BasketballApi basketball;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        basketball = new BasketballApi(httpClient);
    }

    private ApiResponse mockResponse() {
        ApiResponse r = new ApiResponse();
        r.setCode(0);
        return r;
    }

    @Test
    void testLivescore() {
        when(httpClient.request("basketball", "livescore", null)).thenReturn(mockResponse());
        ApiResponse result = basketball.liveData().livescore();
        assertEquals(0, result.getCode());
        verify(httpClient).request("basketball", "livescore", null);
    }

    @Test
    void testLivescoreChanges() {
        when(httpClient.request("basketball", "livescore/change", null)).thenReturn(mockResponse());
        basketball.liveData().livescoreChanges();
        verify(httpClient).request("basketball", "livescore/change", null);
    }

    @Test
    void testScheduleWithDate() {
        when(httpClient.request("basketball", "schedule", Map.of("date", "2024-01-15"))).thenReturn(mockResponse());
        basketball.liveData().schedule("2024-01-15", null, null);
        verify(httpClient).request("basketball", "schedule", Map.of("date", "2024-01-15"));
    }

    @Test
    void testScheduleWithLeagueId() {
        when(httpClient.request("basketball", "schedule", Map.of("leagueId", "1"))).thenReturn(mockResponse());
        basketball.liveData().schedule(null, "1", null);
        verify(httpClient).request("basketball", "schedule", Map.of("leagueId", "1"));
    }

    @Test
    void testScheduleWithMatchId() {
        when(httpClient.request("basketball", "schedule", Map.of("matchId", "12345"))).thenReturn(mockResponse());
        basketball.liveData().schedule(null, null, "12345");
        verify(httpClient).request("basketball", "schedule", Map.of("matchId", "12345"));
    }

    @Test
    void testLineup() {
        when(httpClient.request("basketball", "lineup", Map.of("matchId", "12345"))).thenReturn(mockResponse());
        basketball.liveData().lineup("12345");
        verify(httpClient).request("basketball", "lineup", Map.of("matchId", "12345"));
    }

    @Test
    void testLiveTextMatchList() {
        when(httpClient.request("basketball", "live_text/match/list", null)).thenReturn(mockResponse());
        basketball.liveData().liveTextMatchList();
        verify(httpClient).request("basketball", "live_text/match/list", null);
    }

    @Test
    void testLiveText() {
        when(httpClient.request("basketball", "live_text", Map.of("matchId", "12345"))).thenReturn(mockResponse());
        basketball.liveData().liveText("12345");
        verify(httpClient).request("basketball", "live_text", Map.of("matchId", "12345"));
    }

    @Test
    void testTransfer() {
        when(httpClient.request("basketball", "transfer", Map.of("day", 7))).thenReturn(mockResponse());
        basketball.liveData().transfer(7);
        verify(httpClient).request("basketball", "transfer", Map.of("day", 7));
    }

    @Test
    void testTeamAll() {
        when(httpClient.request("basketball", "profile/team", null)).thenReturn(mockResponse());
        basketball.profile().team(null);
        verify(httpClient).request("basketball", "profile/team", null);
    }

    @Test
    void testTeamById() {
        when(httpClient.request("basketball", "profile/team", Map.of("teamId", "1"))).thenReturn(mockResponse());
        basketball.profile().team("1");
        verify(httpClient).request("basketball", "profile/team", Map.of("teamId", "1"));
    }

    @Test
    void testTeamSearch() {
        when(httpClient.request("basketball", "profile/team/search", Map.of("name", "Lakers"))).thenReturn(mockResponse());
        basketball.profile().teamSearch("Lakers");
        verify(httpClient).request("basketball", "profile/team/search", Map.of("name", "Lakers"));
    }

    @Test
    void testPlayerAll() {
        when(httpClient.request("basketball", "profile/player", null)).thenReturn(mockResponse());
        basketball.profile().player(null);
        verify(httpClient).request("basketball", "profile/player", null);
    }

    @Test
    void testPlayerById() {
        when(httpClient.request("basketball", "profile/player", Map.of("playerId", "1234"))).thenReturn(mockResponse());
        basketball.profile().player("1234");
        verify(httpClient).request("basketball", "profile/player", Map.of("playerId", "1234"));
    }

    @Test
    void testPlayerSearch() {
        when(httpClient.request("basketball", "profile/player/search", Map.of("name", "LeBron"))).thenReturn(mockResponse());
        basketball.profile().playerSearch("LeBron");
        verify(httpClient).request("basketball", "profile/player/search", Map.of("name", "LeBron"));
    }

    @Test
    void testLeagueCup() {
        when(httpClient.request("basketball", "profile/league/cup", null)).thenReturn(mockResponse());
        basketball.profile().leagueCup();
        verify(httpClient).request("basketball", "profile/league/cup", null);
    }

    @Test
    void testCupStage() {
        when(httpClient.request("basketball", "profile/cup/stage", null)).thenReturn(mockResponse());
        basketball.profile().cupStage();
        verify(httpClient).request("basketball", "profile/cup/stage", null);
    }

    @Test
    void testPlayoffsStage() {
        when(httpClient.request("basketball", "profile/playoffs/stage", null)).thenReturn(mockResponse());
        basketball.profile().playoffsStage();
        verify(httpClient).request("basketball", "profile/playoffs/stage", null);
    }

    @Test
    void testStanding() {
        when(httpClient.request("basketball", "standing", Map.of("leagueId", "1"))).thenReturn(mockResponse());
        basketball.stats().standing("1");
        verify(httpClient).request("basketball", "standing", Map.of("leagueId", "1"));
    }

    @Test
    void testCupStanding() {
        when(httpClient.request("basketball", "cup/standing", Map.of("cupId", "2"))).thenReturn(mockResponse());
        basketball.stats().cupStanding("2");
        verify(httpClient).request("basketball", "cup/standing", Map.of("cupId", "2"));
    }

    @Test
    void testStatsWithMatchId() {
        when(httpClient.request("basketball", "stats", Map.of("matchId", "12345"))).thenReturn(mockResponse());
        basketball.stats().stats("12345", null);
        verify(httpClient).request("basketball", "stats", Map.of("matchId", "12345"));
    }

    @Test
    void testStatsWithDate() {
        when(httpClient.request("basketball", "stats", Map.of("date", "2024-01-15"))).thenReturn(mockResponse());
        basketball.stats().stats(null, "2024-01-15");
        verify(httpClient).request("basketball", "stats", Map.of("date", "2024-01-15"));
    }

    @Test
    void testQuartersStats() {
        when(httpClient.request("basketball", "quarters/stats", Map.of("matchId", "12345"))).thenReturn(mockResponse());
        basketball.stats().quartersStats("12345");
        verify(httpClient).request("basketball", "quarters/stats", Map.of("matchId", "12345"));
    }

    @Test
    void testAnalysis() {
        when(httpClient.request("basketball", "analysis", null)).thenReturn(mockResponse());
        basketball.stats().analysis();
        verify(httpClient).request("basketball", "analysis", null);
    }

    @Test
    void testMatchDetail() {
        when(httpClient.request("basketball", "match/detail", Map.of("matchId", "12345"))).thenReturn(mockResponse());
        basketball.stats().matchDetail("12345");
        verify(httpClient).request("basketball", "match/detail", Map.of("matchId", "12345"));
    }

    @Test
    void testCountry() {
        when(httpClient.request("basketball", "country", null)).thenReturn(mockResponse());
        basketball.common().country();
        verify(httpClient).request("basketball", "country", null);
    }

    @Test
    void testLeagueCupBasic() {
        when(httpClient.request("basketball", "league/cup/basic", null)).thenReturn(mockResponse());
        basketball.common().leagueCupBasic();
        verify(httpClient).request("basketball", "league/cup/basic", null);
    }

    @Test
    void testMatchModify() {
        when(httpClient.request("basketball", "match/modify", null)).thenReturn(mockResponse());
        basketball.common().matchModify();
        verify(httpClient).request("basketball", "match/modify", null);
    }
}
