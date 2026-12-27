package com.gassi.backend.weather;

public record WalkWeatherResponse(
        double temperature,
        double precipitation,
        double windSpeed,
        WalkStatus status,
        String reason
) {
}
