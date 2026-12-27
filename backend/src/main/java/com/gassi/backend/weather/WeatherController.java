package com.gassi.backend.weather;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/current")
    public WalkWeatherResponse getCurrentWeather(
            @RequestParam(defaultValue = "51.656") double lat,
            @RequestParam(defaultValue = "7.090") double lon
    ) {
        return weatherService.getCurrentWalkWeather(lat, lon);
    }
}
