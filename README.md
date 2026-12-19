# HR Employee & Training Management API

![Build and test](https://github.com/Anikybee/HR-Employee-And-Training-Management-App/actions/workflows/build.yml/badge.svg)

A Spring Boot REST API for managing a company's employees, their skills, training programmes, trainers and training enrollments, secured with JWT authentication and role-based access.

Originally built as my Ironhack Java Backend final project, then refactored: proper build setup, bug fixes, error handling, security hardening, and automated tests that run on every push.

## Tech stack

- **Java 17**, **Spring Boot 3.5**
- **Spring Web** – REST controllers
- **Spring Data JPA / Hibernate** – persistence, including entity inheritance (`Training` → `OnlineTraining`)
- **Spring Security + JWT** (auth0 `java-jwt`) – stateless login with `ROLE_USER` / `ROLE_ADMIN`
- **H2** (in-memory, default) and **MySQL** (via Docker Compose)
- **JUnit 5, Mockito, MockMvc** – unit and integration tests
- **GitHub Actions** – builds and tests every push

## Data model

![Database diagram](src/hr_management_db.png)

- An **Employee** has many **Skills** (many-to-many) and attends many **Trainings** (many-to-many).
- A **Training** is run by one or more **Trainers**. `OnlineTraining` extends `Training` with extra fields (JPA `JOINED` inheritance).
- An **Enrollment** links one employee to one training, with a date and a status (`ENROLLED`, `CANCELLED`, ...).
- **Users** log in to the API and have **Roles**.

## Running it

**Requirements:** Java 17+ and Maven.

### Quick start (in-memory database, no setup)

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:8080` with demo data loaded.

### With MySQL

```bash
cp .env.example .env          # then edit .env with your own passwords
docker compose up -d          # starts MySQL
export $(cat .env | xargs)    # makes the values available to the app
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

No passwords or secrets are stored in the code. They come from environment variables (`DB_PASSWORD`, `JWT_SECRET`, ...).

### Run the tests

```bash
mvn test
```

## Using the API

### 1. Log in to get a token

Demo users (password `1234`): `christian` (admin + user), `smith` (admin), `jay` and `dove` (user).

```bash
curl -X POST http://localhost:8080/api/login \
  -H "Content-Type: application/json" \
  -d '{"username": "christian", "password": "1234"}'
```

Response:

```json
{ "access_token": "eyJ0eXAiOiJKV1Qi..." }
```

### 2. Send the token with each request

```bash
curl http://localhost:8080/api/employees \
  -H "Authorization: Bearer <access_token>"
```

Tokens expire after 10 minutes.

### Endpoints

All endpoints need a token except `/api/login` and `/api/greet`.

| Method | Path | Description |
|---|---|---|
| **Employees** | | |
| GET | `/api/employees` | All employees |
| GET | `/api/employees/id/{id}` | One employee |
| GET | `/api/employees/name/{name}` | Search by name |
| GET | `/api/employees/skill/id/{skillId}` | Employees with a skill |
| GET | `/api/employees/training/id/{trainingId}` | Employees in a training |
| POST | `/api/employees` | Create an employee |
| PUT | `/api/employees/{id}` | Update an employee |
| PATCH | `/api/employees/{employeeId}/add/skill/{skillId}` | Give an employee a skill |
| PATCH | `/api/employees/{employeeId}/add/training/{trainingId}` | Add a training to an employee |
| DELETE | `/api/employees/{id}` | Delete an employee |
| **Enrollments** | | |
| GET | `/api/enrollments` | All enrollments |
| GET | `/api/enrollments/enrollment/id/{id}` | One enrollment |
| GET | `/api/enrollments/employee/id/{id}` | Enrollments of an employee |
| GET | `/api/enrollments/training/id/{id}` | Enrollments for a training |
| GET | `/api/enrollments/employee/{employeeId}/training/{trainingId}` | Enrollment of an employee in a training |
| POST | `/api/enrollments` | Create an enrollment |
| PATCH | `/api/enrollments/{enrollmentId}/add/employee/{employeeId}/add/training/{trainingId}` | Set the employee and training of an enrollment |
| DELETE | `/api/enrollments/delete/{id}` | Delete an enrollment |
| **Trainings** | | |
| GET | `/api/trainings` | All trainings |
| GET | `/api/trainings/id/{id}` | One training |
| GET | `/api/trainings/name/{name}` | Search by name |
| GET | `/api/trainings/trainer/id/{id}` | Trainings run by a trainer |
| POST | `/api/trainings` | Create a training |
| PUT | `/api/trainings/{id}` | Update a training |
| PATCH | `/api/trainings/{trainingId}/add/trainer/{trainerId}` | Assign a trainer |
| DELETE | `/api/trainings/delete/{id}` | Delete a training |
| **Skills** | | |
| GET | `/api/skills` | All skills |
| GET | `/api/skills/id/{id}` | One skill |
| GET | `/api/skills/name/{name}` | Search by name |
| POST | `/api/skills` | Create a skill |
| PUT | `/api/skills/{id}` | Update a skill |
| DELETE | `/api/skills/delete/{id}` | Delete a skill |
| **Trainers** | | |
| GET | `/api/trainers` | All trainers |
| GET | `/api/trainers/id/{id}` | One trainer |
| GET | `/api/trainers/name/{name}` | Search by name |
| POST | `/api/trainers` | Create a trainer |
| PUT | `/api/trainers/{id}` | Update a trainer |
| DELETE | `/api/trainers/delete/{id}` | Delete a trainer |
| **Users & roles** | | |
| POST | `/api/login` | Log in, returns a JWT |
| GET | `/api/users` | All users (`ROLE_USER` or `ROLE_ADMIN`) |
| POST | `/api/users` | Create a user (`ROLE_ADMIN`) |
| POST | `/api/roles` | Create a role (`ROLE_ADMIN`) |
| POST | `/api/roles/add-to-user` | Give a user a role (`ROLE_ADMIN`) |

### Errors

| Status | When |
|---|---|
| 401 Unauthorized | No token, invalid/expired token, or wrong login |
| 403 Forbidden | Logged in, but your role isn't allowed |
| 404 Not Found | The record doesn't exist, e.g. `{"title": "Resource not found", "detail": "Employee not found with id: 99"}` |

## Project structure

```
src/main/java/com/ironhack/hrmanagementapp
├── controller/   REST endpoints
├── service/      business logic
├── repository/   Spring Data JPA repositories
├── model/        JPA entities
├── dto/          request objects (login, role assignment)
├── enums/        statuses and modes
├── exception/    404 handling (ResourceNotFoundException + global handler)
├── security/     Spring Security config, JWT service and filters
└── demo/         demo data loaded on startup
```

## Tests

- **Unit tests** (`service/*Test`): service logic with mocked repositories (Mockito).
- **Integration tests** (`ApiIntegrationTest`): the full app with an in-memory database. They log in, use the token, and check status codes, 404 messages, role permissions, and that passwords are never returned.

## Author

**Anikybee** · [GitHub](https://github.com/Anikybee)
