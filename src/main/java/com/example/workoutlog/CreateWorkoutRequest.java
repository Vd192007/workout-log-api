package com.example.workoutlog;

import java.time.LocalDate;

public class CreateWorkoutRequest {
    private String sport;
    private String coach;
    private String notes;
    private int durationMinutes;
    private LocalDate date;

    public String getSport() {
        return sport;
    }

    public String getCoach() {
        return coach;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setCoach(String coach) {
        this.coach = coach;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
