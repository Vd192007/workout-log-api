# Workout Log API

REST API for logging workouts across different sports. Each workout stores
a sport, date, and duration. Coach and notes are optional.

Built with Java 21, Spring Boot, JdbcTemplate, and PostgreSQL.

## Run locally

Requirements: JDK 21 and Docker Desktop.

From the project directory in PowerShell:

```powershell
.\mvnw.cmd "-Dtest=WorkoutControllerTest" package
$env:DB_PASSWORD = Read-Host "Choose a password for the Docker database"
docker compose up -d --build --wait
```

On first launch, PostgreSQL creates the table from `schema.sql`.
The database password is set when the Docker volume is first initialized.
Reuse that password on subsequent runs with the same volume.

Once Spring Boot has started, check the API:

```powershell
curl.exe -i "http://127.0.0.1:8082/workouts"
```

A fresh database returns `200 OK` with `[]`.

## API endpoints

| Method | Path | Purpose |
| --- | --- | --- |
| GET | `/workouts` | List workouts |
| GET | `/workouts/{id}` | Get one workout |
| POST | `/workouts` | Create a workout |
| PUT | `/workouts/{id}` | Replace a workout's details |
| DELETE | `/workouts/{id}` | Delete a workout |

Example request body for POST or PUT:

```json
{
  "sport": "Running",
  "durationMinutes": 25,
  "date": "2026-12-13"
}
```

## Run controller tests

```powershell
.\mvnw.cmd "-Dtest=WorkoutControllerTest" test
```

The tests cover successful creation and rejection of zero duration.
They use a mock repository and do not require PostgreSQL.

## Stop the application

```powershell
docker compose down
```

The Docker volume retains the workout records.