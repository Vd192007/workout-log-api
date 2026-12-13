package com.example.workoutlog;

import java.time.LocalDate;

public class Workout {
    private long id;
    private String sport;
    private String coach;
    private String notes;
    private int durationMinutes;
    private LocalDate date;

    public Workout(long id, String sport, String coach, String notes, int durationMinutes, LocalDate date){
        this.id = id;
        this.sport = sport;
        this.coach = coach;
        this.notes = notes;
        this.durationMinutes = durationMinutes;
        this.date = date;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public LocalDate getDate() {
        return date;
    }

    public long getId() {
        return id;
    }

    public String getCoach() {
        return coach;
    }

    public String getNotes() {
        return notes;
    }

    public String getSport() {
        return sport;
    }
}
