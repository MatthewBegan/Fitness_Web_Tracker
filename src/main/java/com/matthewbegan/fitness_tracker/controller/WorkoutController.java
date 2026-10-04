package com.matthewbegan.fitness_tracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.matthewbegan.fitness_tracker.model.WorkoutSession;
import com.matthewbegan.fitness_tracker.service.WorkoutSessionService;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;


@Controller 
public class WorkoutController {
    
    private final WorkoutSessionService service;

    public WorkoutController(WorkoutSessionService service) {
        this.service = service;
    }
    

    @GetMapping("/workouts/new")
    public String showNewWorkoutForm() {
        return "workout/new";
    }

    
    @PostMapping("/workouts")
    public String startWorkout(
            @RequestParam("title") String title,
            @RequestParam(value = "notes", defaultValue = "") String notes) {

        WorkoutSession workout = service.startWorkout(title, notes);
        return "redirect:/workouts/" + workout.getId();
    }

    @GetMapping("/workouts/{id}")
    public String showWorkout(@PathVariable("id") long id, Model model) {
        WorkoutSession workout = service.getWorkout(id);
        model.addAttribute("workout", workout);
        return "workout/detail";
    }

    @PostMapping("/workouts/{id}/finish")
    public String finishWorkout(@PathVariable("id") long id) {
        service.finishWorkout(id);
        return "redirect:/workouts/" + id;
    }
        
}
