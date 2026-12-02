package com.matthewbegan.fitness_tracker.repository;

import com.matthewbegan.fitness_tracker.model.WorkoutExercise;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WorkoutExerciseRepository extends JpaRepository<WorkoutExercise, Long> {
    List<WorkoutExercise> findByWorkoutIdOrderByIdAsc(Long workoutId);
}
