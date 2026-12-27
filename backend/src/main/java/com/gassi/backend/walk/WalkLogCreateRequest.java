package com.gassi.backend.walk;

import com.gassi.backend.weather.WalkStatus;

public record WalkLogCreateRequest(
        int durationMinutes,
        WalkStatus weatherStatus,
        String memo,
        String walker
) { }
