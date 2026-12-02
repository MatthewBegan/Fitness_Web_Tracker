package com.matthewbegan.fitness_tracker.repository;

import com.matthewbegan.fitness_tracker.model.WorkoutSet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WorkoutSetRepository extends JpaRepository<WorkoutSet, Long> {
    List<WorkoutSet> findByWorkoutExerciseIdOrderBySetNumberAsc(Long workoutExerciseId);
    long countByWorkoutExerciseId(Long workoutExerciseId);
}
