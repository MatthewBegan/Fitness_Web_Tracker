package com.matthewbegan.fitness_tracker.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class WorkoutSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String notes;

    private LocalDateTime startedAt;
    private LocalDateTime completedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WorkoutStatus status;

    protected WorkoutSession() {}

    public WorkoutSession(String title, String notes) {
        this.title = title;
        this.notes = notes;
        this.startedAt = LocalDateTime.now();
        this.status = WorkoutStatus.IN_PROGRESS;
    }

    public void finish() {
        if (status == WorkoutStatus.COMPLETED) {
            throw new IllegalStateException("Workout is already completed");
        }
        status = WorkoutStatus.COMPLETED;
        completedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getNotes() { return notes; }
    public LocalDateTime getStartedAt() { return startedAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public WorkoutStatus getStatus() { return status; }
}
