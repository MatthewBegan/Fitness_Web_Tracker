package com.matthewbegan.fitness_tracker.service;

import com.matthewbegan.fitness_tracker.model.WorkoutSession;
import com.matthewbegan.fitness_tracker.repository.WorkoutSessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class WorkoutSessionService {
    private final WorkoutSessionRepository repository;

    public WorkoutSessionService(WorkoutSessionRepository repository) {
        this.repository = repository;
    }

    public WorkoutSession startWorkout(String title, String notes) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Workout title is required");
        }
        return repository.save(new WorkoutSession(title.trim(), notes));
    }

    public WorkoutSession getWorkout(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Workout not found"));
    }

    public List<WorkoutSession> getAllWorkouts() {
        return repository.findAllByOrderByStartedAtDesc();
    }

    @Transactional
    public void finishWorkout(Long id) {
        getWorkout(id).finish();
    }
}
