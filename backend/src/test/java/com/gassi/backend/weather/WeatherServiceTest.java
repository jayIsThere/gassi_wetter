package com.gassi.backend.weather;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {

    @Mock
    private OpenMeteoClient openMeteoClient;

    @InjectMocks
    private WeatherService weatherService;

    @Test
    void returnsGoodWhenWeatherIsMild() {
        // OpenMeteoResponse.Current 레코드의 필드 순서에 맞게 인자 배치 확인 필요
        var mockResponse = new OpenMeteoResponse(
                new OpenMeteoResponse.Current(15.0, 0.0, 10.0, 0)
        );
        when(openMeteoClient.fetchCurrentWeather(51.656, 7.090)).thenReturn(mockResponse);

        WalkWeatherResponse result = weatherService.getCurrentWalkWeather(51.656, 7.090);

        assertThat(result.status()).isEqualTo(WalkStatus.GOOD);
    }

    @Test
    void returnsCautionWhenWindIsStrong() {
        var mockResponse = new OpenMeteoResponse(
                new OpenMeteoResponse.Current(15.0, 0.0, 25.0, 1)
        );
        when(openMeteoClient.fetchCurrentWeather(51.656, 7.090)).thenReturn(mockResponse);

        WalkWeatherResponse result = weatherService.getCurrentWalkWeather(51.656, 7.090);

        assertThat(result.status()).isEqualTo(WalkStatus.CAUTION);
    }

    @Test
    void returnsAvoidWhenHeavyRain() {
        var mockResponse = new OpenMeteoResponse(
                new OpenMeteoResponse.Current(15.0, 3.5, 10.0, 65)
        );
        when(openMeteoClient.fetchCurrentWeather(51.656, 7.090)).thenReturn(mockResponse);

        WalkWeatherResponse result = weatherService.getCurrentWalkWeather(51.656, 7.090);

        assertThat(result.status()).isEqualTo(WalkStatus.AVOID);
    }
}