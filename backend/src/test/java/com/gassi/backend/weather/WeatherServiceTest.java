package com.gassi.backend.weather;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {

    @Mock
    private OpenWeatherClient openWeatherClient;

    @InjectMocks
    private WeatherService weatherService;

    @Test
    void returnsGoodWhenWeatherIsMild() {
        var mockResponse = new OpenWeatherResponse(
                new OpenWeatherResponse.Main(15.0),
                new OpenWeatherResponse.Wind(2.8), // 약 10.1 km/h
                null,
                null,
                List.of(new OpenWeatherResponse.WeatherCondition(800))
        );
        when(openWeatherClient.fetchCurrentWeather(51.656, 7.090)).thenReturn(mockResponse);

        WalkWeatherResponse result = weatherService.getCurrentWalkWeather(51.656, 7.090);

        assertThat(result.status()).isEqualTo(WalkStatus.GOOD);
    }

    @Test
    void returnsCautionWhenWindIsStrong() {
        var mockResponse = new OpenWeatherResponse(
                new OpenWeatherResponse.Main(15.0),
                new OpenWeatherResponse.Wind(7.0), // 약 25.2 km/h
                null,
                null,
                List.of(new OpenWeatherResponse.WeatherCondition(801))
        );
        when(openWeatherClient.fetchCurrentWeather(51.656, 7.090)).thenReturn(mockResponse);

        WalkWeatherResponse result = weatherService.getCurrentWalkWeather(51.656, 7.090);

        assertThat(result.status()).isEqualTo(WalkStatus.CAUTION);
    }

    @Test
    void returnsAvoidWhenHeavyRain() {
        var mockResponse = new OpenWeatherResponse(
                new OpenWeatherResponse.Main(15.0),
                new OpenWeatherResponse.Wind(3.0),
                new OpenWeatherResponse.Precipitation(3.5),
                null,
                List.of(new OpenWeatherResponse.WeatherCondition(502))
        );
        when(openWeatherClient.fetchCurrentWeather(51.656, 7.090)).thenReturn(mockResponse);

        WalkWeatherResponse result = weatherService.getCurrentWalkWeather(51.656, 7.090);

        assertThat(result.status()).isEqualTo(WalkStatus.AVOID);
    }
}