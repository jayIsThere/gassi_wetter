package com.gassi.backend.walk;

import org.springframework.data.annotation.Id;

import java.util.List;

public interface WalkLogRepository extends org.springframework.data.jpa.repository.JpaRepository<WalkLog, Long> {
    List<WalkLog> findAllByOrderByWalkedAtDesc();
}
