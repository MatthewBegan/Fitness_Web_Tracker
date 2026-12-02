package com.matthewbegan.fitness_tracker.model;

import jakarta.persistence.*;

@Entity
public class WorkoutExercise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "workout_id", nullable = false)
    private WorkoutSession workout;

    @ManyToOne(optional = false)
    @JoinColumn(name = "exercise_id", nullable = false)
    private Exercise exercise;

    protected WorkoutExercise() {}

    public WorkoutExercise(WorkoutSession workout, Exercise exercise) {
        this.workout = workout;
        this.exercise = exercise;
    }

    public Long getId() { return id; }
    public WorkoutSession getWorkout() { return workout; }
    public Exercise getExercise() { return exercise; }
}
