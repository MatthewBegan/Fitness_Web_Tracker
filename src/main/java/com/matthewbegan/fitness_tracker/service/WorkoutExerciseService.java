package com.matthewbegan.fitness_tracker.service;

import com.matthewbegan.fitness_tracker.model.*;
import com.matthewbegan.fitness_tracker.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class WorkoutExerciseService {
    private final WorkoutExerciseRepository repository;
    private final WorkoutSessionRepository workoutRepository;
    private final ExerciseRepository exerciseRepository;

    private final WorkoutSetRepository workoutSetRepository;

    public WorkoutExerciseService(WorkoutExerciseRepository repository,
                                  WorkoutSessionRepository workoutRepository,
                                  ExerciseRepository exerciseRepository,
                                  WorkoutSetRepository workoutSetRepository) {
        this.repository = repository;
        this.workoutRepository = workoutRepository;
        this.exerciseRepository = exerciseRepository;

        // NEW: Initialize the set repository
        this.workoutSetRepository = workoutSetRepository;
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

    @Transactional
    public void removeExercise(Long workoutId, Long workoutExerciseId) {

        WorkoutSession workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new IllegalArgumentException("Workout not found"));

        if (workout.getStatus() != WorkoutStatus.IN_PROGRESS) {
            throw new IllegalStateException("Cannot modify a completed workout");
        }

        WorkoutExercise workoutExercise = repository.findById(workoutExerciseId)
                .orElseThrow(() -> new IllegalArgumentException("Workout exercise not found"));

        if (!workoutExercise.getWorkout().getId().equals(workoutId)) {
            throw new IllegalArgumentException("Exercise does not belong to this workout");
        }

        workoutSetRepository.deleteByWorkoutExerciseId(workoutExerciseId);
        workoutSetRepository.flush();


        repository.delete(workoutExercise);
    }

    public List<WorkoutExercise> getWorkoutExercises(Long workoutId) {
        return repository.findByWorkoutIdOrderByIdAsc(workoutId);
    }
}