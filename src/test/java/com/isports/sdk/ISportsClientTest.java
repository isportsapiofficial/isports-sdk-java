package com.isports.sdk;

import com.isports.sdk.football.FootballApi;
import com.isports.sdk.basketball.BasketballApi;
import com.isports.sdk.exception.AuthenticationException;
import com.isports.sdk.model.ApiResponse;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for ISportsClient initialization and structure.
 */
public class ISportsClientTest {

    @Test
    public void testInit() {
        ISportsClient client = new ISportsClient("test_key");
        assertNotNull(client);
    }

    @Test
    public void testInitWithTimeout() {
        ISportsClient client = new ISportsClient("test_key", 60);
        assertNotNull(client);
    }

    @Test
    public void testInitNullKey() {
        assertThrows(IllegalArgumentException.class, () -> new ISportsClient(null));
    }

    @Test
    public void testInitBlankKey() {
        assertThrows(IllegalArgumentException.class, () -> new ISportsClient("  "));
    }

    @Test
    public void testFootballApiAccess() {
        ISportsClient client = new ISportsClient("test_key");
        assertNotNull(client.football());
        assertNotNull(client.football().liveData());
        assertNotNull(client.football().profile());
        assertNotNull(client.football().stats());
        assertNotNull(client.football().odds());
        assertNotNull(client.football().common());
    }

    @Test
    public void testBasketballApiAccess() {
        ISportsClient client = new ISportsClient("test_key");
        assertNotNull(client.basketball());
        assertNotNull(client.basketball().liveData());
        assertNotNull(client.basketball().profile());
        assertNotNull(client.basketball().stats());
        assertNotNull(client.basketball().common());
    }

    @Test
    public void testAsyncClientInit() {
        ISportsAsyncClient client = new ISportsAsyncClient("test_key");
        assertNotNull(client);
        assertNotNull(client.football());
        assertNotNull(client.basketball());
        client.close();
    }

    @Test
    public void testAsyncClientWithTimeout() {
        ISportsAsyncClient client = new ISportsAsyncClient("test_key", 60);
        assertNotNull(client);
        client.close();
    }
}
