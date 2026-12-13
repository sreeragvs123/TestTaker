# TestTaker

A test platform where teachers create tests and students take them.

**Main goal:** a system shutdown or crash during a test must never lose the student's answers or timer.

## Tech Stack

| Part | Technology |
|------|------------|
| Backend | Spring Boot (Java) |
| Database | MongoDB |
| Workflow engine | Temporal |
| Frontend | Flutter (Windows desktop app) |

## How It Works

- The **server owns the test**, not the student's PC.
- One **Temporal workflow** runs per student attempt.
- Each answer is sent to the workflow as a **signal**.
- The **deadline is fixed on the server** (start time + duration). Remaining time is calculated on the server.
- A **durable timer** auto-submits the test at the deadline, even if nobody is connected.
- A **query** returns the saved answers and the deadline, so the app can resume after a shutdown.
- An **activity** saves the final result to MongoDB when the workflow ends.
- The Flutter app shows the **server's time**, never the local clock.
- The clock keeps running during a shutdown.

## Project Structure

```
testtaker/
├── backend/     # Spring Boot + Temporal + MongoDB
├── frontend/    # Flutter Windows app
└── README.md
```

## Prerequisites

- Java 17 or newer
- Maven or Gradle
- [Temporal CLI](https://docs.temporal.io/cli)
- MongoDB (local or Atlas)
- Flutter SDK with Windows desktop enabled
- Visual Studio with the "Desktop development with C++" workload

## Getting Started

### 1. Start the Temporal dev server

```bash
temporal server start-dev
```

The Temporal web UI is available at http://localhost:8233.

### 2. Run the backend

```bash
cd backend
./mvnw spring-boot:run
```

Temporal connection settings live in `application.yml`:

```yaml
spring:
  temporal:
    connection:
      target: 127.0.0.1:7233
```

### 3. Run the frontend (later stages)

```bash
cd frontend
flutter run -d windows
```

## Build Plan

- [ ] 1. Run Temporal dev server and connect Spring Boot
- [ ] 2. Tiny workflow that waits 30 seconds
- [ ] 3. Kill the app mid-workflow and confirm it still finishes
- [ ] 4. Signals (save answer) and queries (read state)
- [ ] 5. Real timer: ends on submit or deadline
- [ ] 6. Activity that saves the final result to MongoDB
- [ ] 7. REST API for students and teachers
- [ ] 8. Flutter Windows app with resume-on-launch

## Temporal Rules for This Project

- Workflow code must be **deterministic**. Do not use `System.currentTimeMillis()` or `UUID.randomUUID()` inside workflows.
- Database calls go in **activities**, not in workflows.
- Keep workflow data **small** (answers and the deadline only).

## Current Status

Starting Stage 1.
