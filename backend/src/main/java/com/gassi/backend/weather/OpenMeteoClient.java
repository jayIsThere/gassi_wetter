package com.gassi.backend.weather;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OpenMeteoClient {
    private final RestClient restClient;

    public OpenMeteoClient() {
        restClient = RestClient.builder().baseUrl("https://api.open-meteo.com").build();
    }

    public OpenMeteoResponse fetchCurrentWeather(double lat, double lon) {
        return restClient.get()
                .uri(uriBuilder ->  uriBuilder.path("/v1/forecast")
                        .queryParam("latitude", lat)
                        .queryParam("longitude", lon)
                        .queryParam("current", "temperature_2m,precipitation,wind_speed_10m,weather_code")
                        .build())
                .retrieve()
                .body(OpenMeteoResponse.class);
    }
}
