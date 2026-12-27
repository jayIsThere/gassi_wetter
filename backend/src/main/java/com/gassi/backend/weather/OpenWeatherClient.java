package com.gassi.backend.weather;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OpenWeatherClient {

    private final RestClient restClient;
    private final String apiKey;

    public OpenWeatherClient(@Value("${weather.openweather.api-key:}") String apiKey) {
        this.restClient = RestClient.create("https://api.openweathermap.org");
        this.apiKey = apiKey;
    }

    public OpenWeatherResponse fetchCurrentWeather(double latitude, double longitude) {
        return restClient.get()
                .uri("/data/2.5/weather?lat={lat}&lon={lon}&appid={apiKey}&units=metric",
                        latitude, longitude, apiKey)
                .retrieve()
                .body(OpenWeatherResponse.class);
    }
}