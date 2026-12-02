package com.matthewbegan.fitness_tracker.service;

import com.matthewbegan.fitness_tracker.model.*;
import com.matthewbegan.fitness_tracker.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class WorkoutSetService {
    private final WorkoutSetRepository repository;
    private final WorkoutExerciseRepository workoutExerciseRepository;

    public WorkoutSetService(WorkoutSetRepository repository,
                             WorkoutExerciseRepository workoutExerciseRepository) {
        this.repository = repository;
        this.workoutExerciseRepository = workoutExerciseRepository;
    }

    @Transactional
    public WorkoutSet addSet(Long workoutId, Long workoutExerciseId, Integer reps,
                             Double weight, Integer durationSeconds, Double distance) {
        WorkoutExercise entry = workoutExerciseRepository.findById(workoutExerciseId)
                .orElseThrow(() -> new IllegalArgumentException("Workout exercise not found"));
        if (!entry.getWorkout().getId().equals(workoutId)) {
            throw new IllegalArgumentException("Exercise does not belong to this workout");
        }
        if (entry.getWorkout().getStatus() != WorkoutStatus.IN_PROGRESS) {
            throw new IllegalStateException("Cannot modify a completed workout");
        }
        if (reps != null && reps < 0 || weight != null && weight < 0 ||
            durationSeconds != null && durationSeconds < 0 || distance != null && distance < 0) {
            throw new IllegalArgumentException("Set values cannot be negative");
        }
        ExerciseType type = entry.getExercise().getType();
        if (type == ExerciseType.CARDIO && durationSeconds == null && distance == null) {
            throw new IllegalArgumentException("Cardio requires duration or distance");
        }
        if (type != ExerciseType.CARDIO && reps == null) {
            throw new IllegalArgumentException("Reps are required");
        }
        int nextNumber = Math.toIntExact(repository.countByWorkoutExerciseId(workoutExerciseId)) + 1;
        return repository.save(new WorkoutSet(entry, nextNumber, reps, weight, durationSeconds, distance));
    }

    public List<WorkoutSet> getSets(Long workoutExerciseId) {
        return repository.findByWorkoutExerciseIdOrderBySetNumberAsc(workoutExerciseId);
    }
}
