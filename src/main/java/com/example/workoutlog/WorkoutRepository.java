package com.example.workoutlog;

import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDate;
import java.util.*;
@Repository
public class WorkoutRepository {
    private final JdbcTemplate jdbcTemplate;
    public WorkoutRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }
    public List<Workout> findAll(){
        String sql = "SELECT id, sport, coach, notes, duration_minutes, workout_date FROM public.workouts";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            return new Workout(
                    rs.getLong("id"),
                    rs.getString("sport"),
                    rs.getString("coach"),
                    rs.getString("notes"),
                    rs.getInt("duration_minutes"),
                    rs.getObject("workout_date", LocalDate.class)
            );
        });
    }
    public long saveWorkout(CreateWorkoutRequest request) {
        String sql = "INSERT INTO public.workouts (sport, coach, notes, duration_minutes, workout_date) VALUES (?, ?, ?, ?, ?)  RETURNING id";
        return jdbcTemplate.queryForObject(
                sql,
                Long.class,
                request.getSport(),
                request.getCoach(),
                request.getNotes(),
                request.getDurationMinutes(),
                request.getDate()
        );
    }
    public Optional<Workout> findById(long id){
        String sql = "SELECT id, sport, coach, notes, duration_minutes, workout_date FROM public.workouts WHERE id = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            return new Workout(
                    rs.getLong("id"),
                    rs.getString("sport"),
                    rs.getString("coach"),
                    rs.getString("notes"),
                    rs.getInt("duration_minutes"),
                    rs.getObject("workout_date", LocalDate.class)
            );
        }, id).stream().findFirst();
    }
    public int updateWorkout(long id, CreateWorkoutRequest request) {
        String sql = "UPDATE public.workouts SET sport = ?, coach = ?, notes = ?, duration_minutes = ?, workout_date = ? WHERE id = ?";

        return jdbcTemplate.update(
                sql,
                request.getSport(),
                request.getCoach(),
                request.getNotes(),
                request.getDurationMinutes(),
                request.getDate(),
                id
        );
    }
    public int deleteWorkout(long id) {
        String sql = "DELETE FROM public.workouts WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
    public List<Workout> findBySport(String sport){
        String sql = "SELECT id, sport, coach, notes, duration_minutes, workout_date FROM public.workouts WHERE sport = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            return new Workout(
                    rs.getLong("id"),
                    rs.getString("sport"),
                    rs.getString("coach"),
                    rs.getString("notes"),
                    rs.getInt("duration_minutes"),
                    rs.getObject("workout_date", LocalDate.class)
            );
        }, sport);
    }


}
