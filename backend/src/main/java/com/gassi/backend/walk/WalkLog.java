package com.gassi.backend.walk;

import com.gassi.backend.weather.WalkStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "walk_logs")
public class WalkLog {
    public WalkLog(LocalDateTime walkedAt, int durationMinutes, WalkStatus weatherStatus, String memo) {
        this.walkedAt = walkedAt;
        this.durationMinutes = durationMinutes;
        this.weatherStatus = weatherStatus;
        this.memo = memo;
    }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false)
    LocalDateTime walkedAt;

    @Column(nullable = false)
    int durationMinutes;

    @Enumerated(EnumType.STRING)
    WalkStatus weatherStatus;

    String memo;

    protected WalkLog() {}

    public Long getId() {
        return id;
    }

    public LocalDateTime getWalkedAt() {
        return walkedAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public WalkStatus getWeatherStatus() {
        return weatherStatus;
    }

    public String getMemo() {
        return memo;
    }
}
