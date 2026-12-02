package com.matthewbegan.fitness_tracker.controller;

import com.matthewbegan.fitness_tracker.model.*;
import com.matthewbegan.fitness_tracker.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class WorkoutController {
    private final WorkoutSessionService workoutService;
    private final ExerciseService exerciseService;
    private final WorkoutExerciseService workoutExerciseService;
    private final WorkoutSetService workoutSetService;

    public WorkoutController(WorkoutSessionService workoutService,
                             ExerciseService exerciseService,
                             WorkoutExerciseService workoutExerciseService,
                             WorkoutSetService workoutSetService) {
        this.workoutService = workoutService;
        this.exerciseService = exerciseService;
        this.workoutExerciseService = workoutExerciseService;
        this.workoutSetService = workoutSetService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/workouts";
    }

    @GetMapping("/workouts")
    public String listWorkouts(Model model) {
        model.addAttribute("workouts", workoutService.getAllWorkouts());
        return "workout/list";
    }

    @GetMapping("/workouts/new")
    public String showNewWorkoutForm() {
        return "workout/new";
    }

    @PostMapping("/workouts")
    public String startWorkout(@RequestParam("title") String title,
                               @RequestParam(value = "notes", defaultValue = "") String notes) {
        WorkoutSession workout = workoutService.startWorkout(title, notes);
        return "redirect:/workouts/" + workout.getId();
    }

    @GetMapping("/workouts/{id}")
    public String showWorkout(@PathVariable("id") Long id, Model model) {
        WorkoutSession workout = workoutService.getWorkout(id);
        List<WorkoutExercise> entries = workoutExerciseService.getWorkoutExercises(id);
        Map<Long, List<WorkoutSet>> setsByExercise = new LinkedHashMap<>();
        for (WorkoutExercise entry : entries) {
            setsByExercise.put(entry.getId(), workoutSetService.getSets(entry.getId()));
        }
        model.addAttribute("workout", workout);
        model.addAttribute("exercises", exerciseService.getAllExercises());
        model.addAttribute("workoutExercises", entries);
        model.addAttribute("setsByExercise", setsByExercise);
        model.addAttribute("exerciseTypes", ExerciseType.values());
        return "workout/detail";
    }

    @PostMapping("/workouts/{id}/exercises")
    public String addExercise(@PathVariable("id") Long id,
                              @RequestParam("exerciseId") Long exerciseId) {
        workoutExerciseService.addExercise(id, exerciseId);
        return "redirect:/workouts/" + id;
    }

    @PostMapping("/workouts/{id}/exercises/{entryId}/delete")
    public String removeExercise(@PathVariable("id") Long id,
                                @PathVariable("entryId") Long entryId) {

        workoutExerciseService.removeExercise(id, entryId);

        return "redirect:/workouts/" + id;
    }

    @PostMapping("/workouts/{id}/exercises/new")
    public String createAndAddExercise(@PathVariable("id") Long id,
                                       @RequestParam("name") String name,
                                       @RequestParam("type") ExerciseType type) {
        if (workoutService.getWorkout(id).getStatus() != WorkoutStatus.IN_PROGRESS) {
            throw new IllegalStateException("Cannot modify a completed workout");
        }
        Exercise exercise = exerciseService.createExercise(name, type);
        workoutExerciseService.addExercise(id, exercise.getId());
        return "redirect:/workouts/" + id;
    }

    @PostMapping("/workouts/{id}/exercises/{entryId}/sets")
    public String addSet(@PathVariable("id") Long id,
                         @PathVariable("entryId") Long entryId,
                         @RequestParam(value = "reps", required = false) Integer reps,
                         @RequestParam(value = "weight", required = false) Double weight,
                         @RequestParam(value = "durationSeconds", required = false) Integer durationSeconds,
                         @RequestParam(value = "distance", required = false) Double distance) {
        workoutSetService.addSet(id, entryId, reps, weight, durationSeconds, distance);
        return "redirect:/workouts/" + id;
    }

    @PostMapping("/workouts/{id}/finish")
    public String finishWorkout(@PathVariable("id") Long id) {
        workoutService.finishWorkout(id);
        return "redirect:/workouts/" + id;
    }
}
