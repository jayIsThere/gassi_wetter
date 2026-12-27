package com.gassi.backend.walk;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class WalkLogService {
    private WalkLogRepository walkLogRepository;
    public WalkLogService(WalkLogRepository walkLogRepository) {
        this.walkLogRepository = walkLogRepository;
    }

    public WalkLogResponse createWalkLog(WalkLogCreateRequest request) {
      WalkLog walkLog = new WalkLog(LocalDateTime.now(), request.durationMinutes(), request.weatherStatus(), request.memo(), request.walker());
      WalkLog saved = walkLogRepository.save(walkLog);
      return new WalkLogResponse(saved.getId(), saved.getWalkedAt(), saved.getDurationMinutes(), saved.getWeatherStatus(), saved.getMemo(), saved.getWalker());
    }

    public List<WalkLogResponse> getAllWalkLogs() {
        List<WalkLog> walkLogs = walkLogRepository.findAllByOrderByWalkedAtDesc();
        return walkLogs.stream().map(log -> new WalkLogResponse(
                log.getId(),
                log.getWalkedAt(),
                log.getDurationMinutes(),
                log.getWeatherStatus(),
                log.getMemo(),
                log.getWalker()
        )).toList();
    }

    public void deleteWalkLog(Long id) {
        walkLogRepository.deleteById(id);
    }
}
