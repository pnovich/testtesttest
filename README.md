# Task CRUD Service

Невеликий REST-сервіс на Spring Boot з in-memory базою H2. Модель даних:

`Project (1) -> (many) Task (1) -> (many) TaskComment`.

Після старту база автоматично наповнюється трьома проєктами, п'ятьма задачами та коментарями.

## Запуск

Потрібен Java 21 і Maven.

```bash
mvn spring-boot:run
```

Сервіс буде доступний за `http://localhost:8080`.

## API

| Method | URL | Description |
| --- | --- | --- |
| GET | `/api/tasks` | Усі задачі |
| GET | `/api/tasks/{id}` | Задача за ID |
| POST | `/api/tasks` | Створити задачу |
| PUT | `/api/tasks/{id}` | Оновити задачу |
| DELETE | `/api/tasks/{id}` | Видалити задачу |
| PUT | `/api/tasks/{taskId}/project/{projectId}` | Призначити задачу проєкту |
| GET/POST | `/api/tasks/{taskId}/comments` | Перегляд / додавання коментарів |
| GET/POST | `/api/projects` | Перегляд / створення проєктів |
| GET | `/api/projects/n-plus-one-demo` | Навмисна демонстрація проблеми N+1 |

Приклад тіла для `POST` або `PUT`:

```json
{
  "title": "Купити молоко",
  "description": "2 літри",
  "completed": false
}
```

H2 Console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:tasksdb`  
User: `sa`; пароль порожній.

## Перевірка

```bash
mvn test
```

## N+1 для демонстрації

Викличте `GET /api/projects/n-plus-one-demo`. Сервіс спочатку отримує всі проєкти одним SQL-запитом, а потім під час `project.getTasks().size()` виконує ще один запит на задачі для кожного проєкту. SQL видно в консолі, оскільки `spring.jpa.show-sql=true`.
