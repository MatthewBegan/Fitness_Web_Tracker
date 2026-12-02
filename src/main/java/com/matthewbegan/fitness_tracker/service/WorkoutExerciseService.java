package com.matthewbegan.fitness_tracker.service;

import com.matthewbegan.fitness_tracker.model.*;
import com.matthewbegan.fitness_tracker.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WorkoutExerciseService {
    private final WorkoutExerciseRepository repository;
    private final WorkoutSessionRepository workoutRepository;
    private final ExerciseRepository exerciseRepository;

    public WorkoutExerciseService(WorkoutExerciseRepository repository,
                                  WorkoutSessionRepository workoutRepository,
                                  ExerciseRepository exerciseRepository) {
        this.repository = repository;
        this.workoutRepository = workoutRepository;
        this.exerciseRepository = exerciseRepository;
    }

    public WorkoutExercise addExercise(Long workoutId, Long exerciseId) {
        WorkoutSession workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new IllegalArgumentException("Workout not found"));
        if (workout.getStatus() != WorkoutStatus.IN_PROGRESS) {
            throw new IllegalStateException("Cannot modify a completed workout");
        }
        Exercise exercise = exerciseRepository.findById(exerciseId)
                .orElseThrow(() -> new IllegalArgumentException("Exercise not found"));
        return repository.save(new WorkoutExercise(workout, exercise));
    }

    public List<WorkoutExercise> getWorkoutExercises(Long workoutId) {
        return repository.findByWorkoutIdOrderByIdAsc(workoutId);
    }
}
