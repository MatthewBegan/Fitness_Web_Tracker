package com.matthewbegan.fitness_tracker.model;

import jakarta.persistence.*;

@Entity
@Table(name = "workout_set")
public class WorkoutSet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "workout_exercise_id", nullable = false)
    private WorkoutExercise workoutExercise;

    @Column(nullable = false)
    private Integer setNumber;

    private Integer reps;
    private Double weight;
    private Integer durationSeconds;
    private Double distance;

    protected WorkoutSet() {}

    public WorkoutSet(WorkoutExercise workoutExercise, Integer setNumber, Integer reps,
                      Double weight, Integer durationSeconds, Double distance) {
        this.workoutExercise = workoutExercise;
        this.setNumber = setNumber;
        this.reps = reps;
        this.weight = weight;
        this.durationSeconds = durationSeconds;
        this.distance = distance;
    }

    public Long getId() { return id; }
    public WorkoutExercise getWorkoutExercise() { return workoutExercise; }
    public Integer getSetNumber() { return setNumber; }
    public Integer getReps() { return reps; }
    public Double getWeight() { return weight; }
    public Integer getDurationSeconds() { return durationSeconds; }
    public Double getDistance() { return distance; }
}
