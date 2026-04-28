package com.isports.sdk.football;

import com.isports.sdk.model.ApiResponse;

/**
 * Football Common APIs - utility endpoints available with any paid plan.
 */
public class FootballCommon {
    private final Object httpClient;

    FootballCommon(Object httpClient) {
        this.httpClient = httpClient;
    }

    private ApiResponse request(String endpoint) {
        if (httpClient instanceof com.isports.sdk.http.HttpClient) {
            return ((com.isports.sdk.http.HttpClient) httpClient).request("football", endpoint, null);
        } else if (httpClient instanceof com.isports.sdk.http.AsyncHttpClient) {
            return ((com.isports.sdk.http.AsyncHttpClient) httpClient).request("football", endpoint, null).join();
        } else {
            throw new IllegalStateException("Unknown client type");
        }
    }

    public ApiResponse leagueCupBasic() { return request("league/cup/basic"); }
    public ApiResponse teamModify() { return request("team/modify"); }
    public ApiResponse playerModify() { return request("player/modify"); }
    public ApiResponse matchModify() { return request("match/modify"); }
    public ApiResponse country() { return request("country"); }
    public ApiResponse providerEu() { return request("provider/eu"); }
    public ApiResponse providerAsia() { return request("provider/asia"); }
    public ApiResponse providerCrown() { return request("provider/crown"); }
    public ApiResponse providerBet365() { return request("provider/bet365"); }
    public ApiResponse providerWilliam() { return request("provider/william"); }
    public ApiResponse providerLadbrokes() { return request("provider/ladbrokes"); }
    public ApiResponse providerPinnacle() { return request("provider/pinnacle"); }
}
