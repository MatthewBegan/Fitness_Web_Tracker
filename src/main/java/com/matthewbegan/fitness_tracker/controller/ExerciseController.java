package com.matthewbegan.fitness_tracker.controller;

import com.matthewbegan.fitness_tracker.model.Exercise;
import com.matthewbegan.fitness_tracker.model.ExerciseType;
import com.matthewbegan.fitness_tracker.service.ExerciseService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {
    private final ExerciseService service;

    public ExerciseController(ExerciseService service) {
        this.service = service;
    }

    @GetMapping
    public List<Exercise> getExercises() {
        return service.getAllExercises();
    }

    @PostMapping
    public Exercise createExercise(@RequestParam String name, @RequestParam ExerciseType type) {
        return service.createExercise(name, type);
    }
}
