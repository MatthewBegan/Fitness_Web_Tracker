package com.matthewbegan.fitness_tracker.repository;

import com.matthewbegan.fitness_tracker.model.WorkoutSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {
    List<WorkoutSession> findAllByOrderByStartedAtDesc();
}
