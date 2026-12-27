package com.gassi.backend.walk;

import com.gassi.backend.weather.WalkStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class WalkLogRepositoryTest {

    @Autowired
    private WalkLogRepository walkLogRepository;

    @Test
    void findsWalkLogsOrderedByWalkedAtDesc() {
        WalkLog morningWalk = new WalkLog(
                LocalDateTime.of(2026, 12, 27, 9, 0),
                20,
                WalkStatus.GOOD,
                "Morgenrunde",
                "Philip"
        );
        WalkLog eveningWalk = new WalkLog(
                LocalDateTime.of(2026, 12, 27, 18, 30),
                35,
                WalkStatus.CAUTION,
                "Abendrunde",
                "Philip"
        );

        walkLogRepository.save(morningWalk);
        walkLogRepository.save(eveningWalk);

        List<WalkLog> result = walkLogRepository.findAllByOrderByWalkedAtDesc();

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getMemo()).isEqualTo("Abendrunde");
        assertThat(result.get(1).getMemo()).isEqualTo("Morgenrunde");
    }

    @Test
    void deletesWalkLogById() {
        WalkLog saved = walkLogRepository.save(new WalkLog(
                LocalDateTime.of(2026, 12, 27, 14, 0),
                30,
                WalkStatus.GOOD,
                "Nachmittagsrunde",
                "Philip"
        ));

        walkLogRepository.deleteById(saved.getId());

        assertThat(walkLogRepository.findById(saved.getId())).isEmpty();
    }
}