package com.isports.sdk.football;

import com.isports.sdk.http.HttpClient;
import com.isports.sdk.model.ApiResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.Mockito.*;

/**
 * Tests for Football Odds endpoints.
 */
public class FootballOddsTest {

    @Mock
    private HttpClient httpClient;

    private FootballApi football;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        football = new FootballApi(httpClient);
    }

    private ApiResponse mockResponse() {
        ApiResponse r = new ApiResponse();
        r.setCode(0);
        return r;
    }

    private Map<String, Object> params(String matchId, String leagueId) {
        Map<String, Object> p = new HashMap<>();
        if (matchId != null) p.put("matchId", matchId);
        if (leagueId != null) p.put("leagueId", leagueId);
        return p.isEmpty() ? null : p;
    }

    @Test
    void testAsiaPre() {
        when(httpClient.request("football", "odds/asia/pre", params("12345", null))).thenReturn(mockResponse());
        football.odds().asiaPre("12345", null);
        verify(httpClient).request("football", "odds/asia/pre", params("12345", null));
    }

    @Test
    void testAsiaInplay() {
        when(httpClient.request("football", "odds/asia/inplay", params(null, "39"))).thenReturn(mockResponse());
        football.odds().asiaInplay(null, "39");
        verify(httpClient).request("football", "odds/asia/inplay", params(null, "39"));
    }

    @Test
    void test1x2Pre() {
        when(httpClient.request("football", "odds/1x2/pre", params("12345", null))).thenReturn(mockResponse());
        football.odds().x12Pre("12345", null);
        verify(httpClient).request("football", "odds/1x2/pre", params("12345", null));
    }

    @Test
    void test1x2Inplay() {
        when(httpClient.request("football", "odds/1x2/inplay", params(null, "39"))).thenReturn(mockResponse());
        football.odds().x12Inplay(null, "39");
        verify(httpClient).request("football", "odds/1x2/inplay", params(null, "39"));
    }

    @Test
    void testOuPre() {
        when(httpClient.request("football", "odds/ou/pre", params("12345", null))).thenReturn(mockResponse());
        football.odds().ouPre("12345", null);
        verify(httpClient).request("football", "odds/ou/pre", params("12345", null));
    }

    @Test
    void testOuInplay() {
        when(httpClient.request("football", "odds/ou/inplay", params(null, "39"))).thenReturn(mockResponse());
        football.odds().ouInplay(null, "39");
        verify(httpClient).request("football", "odds/ou/inplay", params(null, "39"));
    }

    @Test
    void testEuroPre() {
        when(httpClient.request("football", "odds/euro/pre", params("12345", null))).thenReturn(mockResponse());
        football.odds().euroPre("12345", null);
        verify(httpClient).request("football", "odds/euro/pre", params("12345", null));
    }

    @Test
    void testEuroInplay() {
        when(httpClient.request("football", "odds/euro/inplay", params(null, "39"))).thenReturn(mockResponse());
        football.odds().euroInplay(null, "39");
        verify(httpClient).request("football", "odds/euro/inplay", params(null, "39"));
    }

    @Test
    void testEuroHistory() {
        when(httpClient.request("football", "odds/euro/history", params("12345", null))).thenReturn(mockResponse());
        football.odds().euroHistory("12345", null);
        verify(httpClient).request("football", "odds/euro/history", params("12345", null));
    }

    @Test
    void testOtherPre() {
        when(httpClient.request("football", "odds/other/pre", params(null, "39"))).thenReturn(mockResponse());
        football.odds().otherPre(null, "39");
        verify(httpClient).request("football", "odds/other/pre", params(null, "39"));
    }

    @Test
    void testOtherInplay() {
        when(httpClient.request("football", "odds/other/inplay", params("12345", null))).thenReturn(mockResponse());
        football.odds().otherInplay("12345", null);
        verify(httpClient).request("football", "odds/other/inplay", params("12345", null));
    }

    @Test
    void testCornersPre() {
        when(httpClient.request("football", "odds/corners/pre", params(null, "39"))).thenReturn(mockResponse());
        football.odds().cornersPre(null, "39");
        verify(httpClient).request("football", "odds/corners/pre", params(null, "39"));
    }

    @Test
    void testCornersInplay() {
        when(httpClient.request("football", "odds/corners/inplay", params("12345", null))).thenReturn(mockResponse());
        football.odds().cornersInplay("12345", null);
        verify(httpClient).request("football", "odds/corners/inplay", params("12345", null));
    }

    @Test
    void testHistory() {
        when(httpClient.request("football", "odds/history", params(null, "39"))).thenReturn(mockResponse());
        football.odds().history(null, "39");
        verify(httpClient).request("football", "odds/history", params(null, "39"));
    }
}
