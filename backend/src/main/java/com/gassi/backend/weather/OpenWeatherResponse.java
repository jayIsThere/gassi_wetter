package com.gassi.backend.weather;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record OpenWeatherResponse(
        Main main,
        Wind wind,
        Precipitation rain,
        Precipitation snow,
        List<WeatherCondition> weather
) {
    public record Main(double temp) {}
    public record Wind(double speed) {}
    public record Precipitation(@JsonProperty("1h") Double oneHour) {}
    public record WeatherCondition(int id) {}
}