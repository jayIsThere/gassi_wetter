package com.gassi.backend.weather;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.web.client.RestClient;

public record OpenMeteoResponse(Current current) {
    public record Current(
            @JsonProperty("temperature_2m") double temperature,
            double precipitation,
            @JsonProperty("wind_speed_10m") double windSpeed,
            @JsonProperty("weather_code") int weatherCode
    ) {}
}
