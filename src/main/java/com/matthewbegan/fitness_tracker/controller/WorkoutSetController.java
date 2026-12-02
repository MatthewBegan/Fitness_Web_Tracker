package com.matthewbegan.fitness_tracker.controller;

import com.matthewbegan.fitness_tracker.model.WorkoutSet;
import com.matthewbegan.fitness_tracker.service.WorkoutSetService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/workouts/{workoutId}/exercises/{entryId}/sets")
public class WorkoutSetController {
    private final WorkoutSetService service;

    public WorkoutSetController(WorkoutSetService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkoutSet> getSets(@PathVariable Long entryId) {
        return service.getSets(entryId);
    }

    @PostMapping
    public WorkoutSet addSet(@PathVariable Long workoutId, @PathVariable Long entryId,
                             @RequestParam(required = false) Integer reps,
                             @RequestParam(required = false) Double weight,
                             @RequestParam(required = false) Integer durationSeconds,
                             @RequestParam(required = false) Double distance) {
        return service.addSet(workoutId, entryId, reps, weight, durationSeconds, distance);
    }
}
