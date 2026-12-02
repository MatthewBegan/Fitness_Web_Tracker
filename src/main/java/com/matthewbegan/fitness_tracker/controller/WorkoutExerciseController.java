package com.matthewbegan.fitness_tracker.controller;

import com.matthewbegan.fitness_tracker.model.WorkoutExercise;
import com.matthewbegan.fitness_tracker.service.WorkoutExerciseService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/workouts/{workoutId}/exercises")
public class WorkoutExerciseController {
    private final WorkoutExerciseService service;

    public WorkoutExerciseController(WorkoutExerciseService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkoutExercise> getExercises(@PathVariable Long workoutId) {
        return service.getWorkoutExercises(workoutId);
    }

    @PostMapping
    public WorkoutExercise addExercise(@PathVariable Long workoutId, @RequestParam Long exerciseId) {
        return service.addExercise(workoutId, exerciseId);
    }
}
