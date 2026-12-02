package com.matthewbegan.fitness_tracker.repository;

import com.matthewbegan.fitness_tracker.model.WorkoutSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface WorkoutSetRepository extends JpaRepository<WorkoutSet, Long> {

    List<WorkoutSet> findByWorkoutExerciseIdOrderBySetNumberAsc(Long workoutExerciseId);

    long countByWorkoutExerciseId(Long workoutExerciseId);

    @Modifying
    @Query("DELETE FROM WorkoutSet s WHERE s.workoutExercise.id = :exerciseId")
    void deleteByWorkoutExerciseId(@Param("exerciseId") Long exerciseId);
}