package com.gassi.backend.walk;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/walks")
public class WalkLogController {
    private final WalkLogService walkLogService;

    public WalkLogController(WalkLogService walkLogService) {
        this.walkLogService = walkLogService;
    }

    @PostMapping
    public WalkLogResponse save(@RequestBody WalkLogCreateRequest request) {
        return walkLogService.createWalkLog(request);
    }

    @GetMapping
    public List<WalkLogResponse> list() {
        return walkLogService.getAllWalkLogs();
    }

    @DeleteMapping("/{id}")
    public void deleteWalkLog(@PathVariable Long id) {
        walkLogService.deleteWalkLog(id);
    }
}
