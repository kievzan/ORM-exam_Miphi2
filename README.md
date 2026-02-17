# Edu - учебная платформа (курсы и модули, уроки и задания, тесты)

## Требования
- JDK 17+
- Maven 3.9+
- PostgreSQL

## Технологический стек
- Spring Boot 3, Hibernate, Spring Data JPA
- PostgreSQL, Testcontainers

## Безопасность
- Spring Security (HTTP Basic) с тестовыми пользователями (in-memory):
    - admin/admin (ROLE_ADMIN)
    - teacher/teacher (ROLE_TEACHER)
    - student/student (ROLE_STUDENT)
- Защищенный доступ:
    - `/api/users/**` — ADMIN
    - `/api/submissions/**`, `/api/quiz-submissions/**` — TEACHER, ADMIN


## Быстрый старт
1. `src/main/resources/application.yml`:
   - `SPRING_DATASOURCE_URL` (по умолчанию `jdbc:postgresql://localhost:5432/edu`)
   - `SPRING_DATASOURCE_USERNAME` (по умолчанию `postgres`)
   - `SPRING_DATASOURCE_PASSWORD` (по умолчанию `postgres`)
2. Запуск:
```bash
mvn spring-boot:run
```

Swagger UI:
`http://localhost:8080/swagger-ui/index.html`

## REST
- `GET /api/users`, `POST /api/users`, `PUT /api/users/{id}`, `GET /api/users/{id}`, `DELETE /api/users/{id}`
- `GET /api/courses`, `POST /api/courses`, `PUT /api/courses/{id}`, `GET /api/courses/{id}`, `DELETE /api/courses/{id}`

## Тесты
- c Testcontainers (PostgreSQL):
```bash
mvn -Dtest=*Test test
```

