package com.matthewbegan.fitness_tracker.service;

import com.matthewbegan.fitness_tracker.repository.WorkoutSessionRepository;
import org.springframework.stereotype.Service;
import com.matthewbegan.fitness_tracker.model.WorkoutSession;
import org.springframework.transaction.annotation.Transactional;


@Service
public class WorkoutSessionService {

    private final WorkoutSessionRepository repository;

    public WorkoutSessionService(WorkoutSessionRepository repository) {
        this.repository = repository;
    }

    public WorkoutSession startWorkout(String title, String notes) {
        WorkoutSession workout = new WorkoutSession(title, notes);
        return repository.save(workout);
    }

    public WorkoutSession getWorkout(long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Workout not found" + id));
    }

    @Transactional
    public WorkoutSession finishWorkout(long id) {
        WorkoutSession workout = getWorkout(id);
        workout.finish();
        return repository.save(workout);
    }

}