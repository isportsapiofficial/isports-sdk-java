package com.isports.sdk.football;

import com.isports.sdk.http.HttpClient;
import com.isports.sdk.model.ApiResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for Football Live Data endpoints.
 */
public class FootballLiveDataTest {

    @Mock
    private HttpClient httpClient;

    private FootballApi football;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        football = new FootballApi(httpClient);
    }

    @Test
    void testLivescoreToday() {
        ApiResponse expected = new ApiResponse();
        expected.setCode(0);
        when(httpClient.request("football", "livescore/today", null)).thenReturn(expected);

        ApiResponse result = football.liveData().livescoreToday();
        assertEquals(0, result.getCode());
        verify(httpClient).request("football", "livescore/today", null);
    }

    @Test
    void testLivescoreChanges() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "livescore/change", null)).thenReturn(expected);

        football.liveData().livescoreChanges();
        verify(httpClient).request("football", "livescore/change", null);
    }

    @Test
    void testScheduleBasicWithDate() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "schedule/basic", java.util.Map.of("date", "2024-01-15")))
            .thenReturn(expected);

        football.liveData().scheduleBasic("2024-01-15", null, null, null, null, null);
        verify(httpClient).request("football", "schedule/basic", java.util.Map.of("date", "2024-01-15"));
    }

    @Test
    void testScheduleBasicWithLeagueId() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "schedule/basic", java.util.Map.of("leagueId", "39")))
            .thenReturn(expected);

        football.liveData().scheduleBasic(null, "39", null, null, null, null);
        verify(httpClient).request("football", "schedule/basic", java.util.Map.of("leagueId", "39"));
    }

    @Test
    void testScheduleBasicWithMatchId() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "schedule/basic", java.util.Map.of("matchId", "12345")))
            .thenReturn(expected);

        football.liveData().scheduleBasic(null, null, "12345", null, null, null);
        verify(httpClient).request("football", "schedule/basic", java.util.Map.of("matchId", "12345"));
    }

    @Test
    void testScheduleResult() {
        ApiResponse expected = new ApiResponse();
        java.util.Map<String, Object> params = new java.util.HashMap<>();
        params.put("date", "2024-01-15");
        params.put("leagueId", "39");
        when(httpClient.request("football", "schedule/result", params)).thenReturn(expected);

        football.liveData().scheduleResult("2024-01-15", "39", null, null, null, null);
        verify(httpClient).request("football", "schedule/result", params);
    }

    @Test
    void testEventsWithMatchId() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "events", java.util.Map.of("matchId", "12345")))
            .thenReturn(expected);

        football.liveData().events("12345");
        verify(httpClient).request("football", "events", java.util.Map.of("matchId", "12345"));
    }

    @Test
    void testEventsWithoutParams() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "events", null)).thenReturn(expected);

        football.liveData().events(null);
        verify(httpClient).request("football", "events", null);
    }

    @Test
    void testLineup() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "lineup", java.util.Map.of("matchId", "12345")))
            .thenReturn(expected);

        football.liveData().lineup("12345");
        verify(httpClient).request("football", "lineup", java.util.Map.of("matchId", "12345"));
    }

    @Test
    void testInjury() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "injury", null)).thenReturn(expected);

        football.liveData().injury();
        verify(httpClient).request("football", "injury", null);
    }

    @Test
    void testLiveText() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "live_text", java.util.Map.of("matchId", "12345")))
            .thenReturn(expected);

        football.liveData().liveText("12345");
        verify(httpClient).request("football", "live_text", java.util.Map.of("matchId", "12345"));
    }

    @Test
    void testStats() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "stats", null)).thenReturn(expected);

        football.liveData().stats();
        verify(httpClient).request("football", "stats", null);
    }

    @Test
    void testCorner() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "corner", null)).thenReturn(expected);

        football.liveData().corner();
        verify(httpClient).request("football", "corner", null);
    }

    @Test
    void testShooting() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "shooting", null)).thenReturn(expected);

        football.liveData().shooting();
        verify(httpClient).request("football", "shooting", null);
    }

    @Test
    void testMatchInsights() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "match/insights", null)).thenReturn(expected);

        football.liveData().matchInsights();
        verify(httpClient).request("football", "match/insights", null);
    }

    @Test
    void testScheduleChanges() {
        ApiResponse expected = new ApiResponse();
        when(httpClient.request("football", "schedule/change", null)).thenReturn(expected);

        football.liveData().scheduleChanges();
        verify(httpClient).request("football", "schedule/change", null);
    }
}
