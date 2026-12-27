package com.gassi.backend.weather;

import org.springframework.stereotype.Service;

@Service
public class WeatherService {
    private final OpenMeteoClient openMeteoClient;

    public WeatherService(OpenMeteoClient openMeteoClient) {
        this.openMeteoClient = openMeteoClient;
    }

    public WalkWeatherResponse getCurrentWalkWeather(double lat, double lon) {
        OpenMeteoResponse.Current current = openMeteoClient.fetchCurrentWeather(lat, lon).current();
        double temperature = current.temperature();
        int weatherCode = current.weatherCode();
        double windSpeed = current.windSpeed();
        double precipitation = current.precipitation();

        WalkStatus status;
        String reason;

        if (precipitation >= 2.0 || windSpeed >= 35.0 || temperature <= -5.0 || temperature >= 30.0 || weatherCode >= 95) {
            status = WalkStatus.AVOID;
            reason = "Avoid for drifting";
        } else if (precipitation > 0.0 || windSpeed >= 20.0 || temperature <= 2.0 || temperature >= 25.0) {
            status = WalkStatus.CAUTION;
            reason = "Caut for drifting";
        } else {
            status = WalkStatus.GOOD;
            reason = "Good for drifting";
        }
        return new WalkWeatherResponse(temperature, precipitation, windSpeed, status, reason);

    }
}
