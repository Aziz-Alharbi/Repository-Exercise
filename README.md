# User repository queries

A Spring Boot exercise in querying users by role, email and age. Only use synthetic records. New passwords are hashed with PBKDF2. Start with a fresh test schema. Existing plaintext accounts must be reset before use.

Send credentials in a JSON body with username and password to `POST /api/v1/user/check`. The old URL-based route has been removed.

[Java sources](src/main/java) · [Configuration](src/main/resources/application.properties)

Run `mvn test-compile` with JDK 17 and Maven. Before running the app, point `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD` at a disposable MySQL schema.

## Original exercise screenshot

<img width="1440" height="900" alt="Screenshot 2025-08-05 at 22 38 03" src="https://github.com/user-attachments/assets/a1e1f211-6492-47f1-b058-2f88cda11923" />
