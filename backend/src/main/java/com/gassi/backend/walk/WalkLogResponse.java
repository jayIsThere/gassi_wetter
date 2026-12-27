package com.gassi.backend.walk;

import com.gassi.backend.weather.WalkStatus;

import java.time.LocalDateTime;

public record WalkLogResponse(
        Long id,
        LocalDateTime walkedAt,
        int durationMinutes,
        WalkStatus weatherStatus,
        String memo,
        String walker
) {
}
