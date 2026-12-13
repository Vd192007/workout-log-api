CREATE TABLE public.workouts (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    sport TEXT NOT NULL CHECK (btrim(sport) <> ''),
    duration_minutes INTEGER NOT NULL CHECK (duration_minutes > 0),
    workout_date DATE NOT NULL,
    coach TEXT,
    notes TEXT
);
