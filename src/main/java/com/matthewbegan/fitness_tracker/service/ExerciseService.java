package com.matthewbegan.fitness_tracker.service;

import com.matthewbegan.fitness_tracker.model.Exercise;
import com.matthewbegan.fitness_tracker.model.ExerciseType;
import com.matthewbegan.fitness_tracker.repository.ExerciseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExerciseService {
    private final ExerciseRepository repository;

    public ExerciseService(ExerciseRepository repository) {
        this.repository = repository;
    }

    public Exercise createExercise(String name, ExerciseType type) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Exercise name is required");
        }
        return repository.save(new Exercise(name.trim(), type));
    }

    public List<Exercise> getAllExercises() {
        return repository.findAllByOrderByNameAsc();
    }
}
