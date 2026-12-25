# Task CRUD Service

A small Spring Boot REST service with an in-memory H2 database. The data model is:

`Project (1) -> (many) Task (1) -> (many) TaskComment`.

On startup, the database is populated with three projects, five tasks, and comments.

## Run

Java 21 and Maven are required.

```bash
mvn spring-boot:run
```

The service is available at `http://localhost:8080`.

## API

| Method | URL | Description |
| --- | --- | --- |
| GET | `/api/tasks` | List all tasks |
| GET | `/api/tasks/{id}` | Get a task by ID |
| POST | `/api/tasks` | Create a task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |
| PUT | `/api/tasks/{taskId}/project/{projectId}` | Assign a task to a project |
| GET/POST | `/api/tasks/{taskId}/comments` | List or add comments |
| GET/POST | `/api/projects` | List or create projects |
| GET | `/api/projects/n-plus-one-demo` | Deliberately demonstrate the N+1 problem |

Example request body for `POST` or `PUT`:

```json
{
  "title": "Buy milk",
  "description": "2 liters",
  "completed": false
}
```

H2 Console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:tasksdb`  
User: `sa`; password is blank.

## Test

```bash
mvn test
```

## N+1 demonstration

Call `GET /api/projects/n-plus-one-demo`. The service first fetches all projects with one SQL query, then `project.getTasks().size()` runs one additional query for each project's tasks. SQL statements are printed to the console because `spring.jpa.show-sql=true`.
