package com.gassi.backend.weather;

import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    private final OpenWeatherClient openWeatherClient;

    public WeatherService(OpenWeatherClient openWeatherClient) {
        this.openWeatherClient = openWeatherClient;
    }

    public WalkWeatherResponse getCurrentWalkWeather(double latitude, double longitude) {
        OpenWeatherResponse response = openWeatherClient.fetchCurrentWeather(latitude, longitude);

        double temperature = Math.round(response.main().temp() * 10.0) / 10.0;
        double windSpeedKmh = Math.round(response.wind().speed() * 3.6 * 10.0) / 10.0;

        double rain = (response.rain() != null && response.rain().oneHour() != null)
                ? response.rain().oneHour() : 0.0;
        double snow = (response.snow() != null && response.snow().oneHour() != null)
                ? response.snow().oneHour() : 0.0;
        double precipitation = Math.round((rain + snow) * 10.0) / 10.0;

        int weatherId = (response.weather() != null && !response.weather().isEmpty())
                ? response.weather().get(0).id() : 800;
        boolean isThunderstorm = weatherId >= 200 && weatherId < 300;

        WalkStatus status;
        String reason;

        if (precipitation >= 2.0 || windSpeedKmh >= 35.0 || temperature <= -5.0 || temperature >= 30.0 || isThunderstorm) {
            status = WalkStatus.AVOID;
            reason = "Starkregen, starker Wind, Gewitter oder extreme Temperaturen – besser abwarten.";
        } else if (precipitation > 0.0 || windSpeedKmh >= 20.0 || temperature <= 2.0 || temperature >= 25.0) {
            status = WalkStatus.CAUTION;
            reason = "Leichter Niederschlag, windig oder recht kühl bzw. warm.";
        } else {
            status = WalkStatus.GOOD;
            reason = "Angenehme Bedingungen für eine Runde mit Luna.";
        }

        return new WalkWeatherResponse(temperature, precipitation, windSpeedKmh, status, reason);
    }
}