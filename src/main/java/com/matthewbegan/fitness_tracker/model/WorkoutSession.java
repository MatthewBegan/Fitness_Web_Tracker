package com.matthewbegan.fitness_tracker.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity

public class WorkoutSession {
    // add six private fields here
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String notes;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    @Enumerated(EnumType.STRING)
    private WorkoutStatus status;

    protected WorkoutSession(){

    }

    public WorkoutSession(String title, String notes) {
        this.title = title;
        this.notes = notes;
        this.startedAt = LocalDateTime.now();
        this.status = WorkoutStatus.IN_PROGRESS;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public WorkoutStatus getStatus() {
        return status;
    }
    
    public void finish() {
        if (status == WorkoutStatus.COMPLETED) {
            throw new IllegalStateException("Workout is already completed.");
        }

        this.completedAt = LocalDateTime.now();
        this.status = WorkoutStatus.COMPLETED;
    }
}


