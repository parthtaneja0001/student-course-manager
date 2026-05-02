# Student Course Manager

Small Spring Boot project that manages two entities (Course and Student) and supports Create, Read and Update operations through JSP based screens.

## Tech Stack
- Spring Boot 3.2.5 (Web, Data JPA, Validation)
- Java 17
- H2 in-memory database
- JSP + JSTL with Spring form tags
- JUnit 5, Mockito

## Run

```bash
mvn spring-boot:run
```

Open `http://localhost:8080` in the browser. The H2 console is available at `http://localhost:8080/h2` (JDBC URL `jdbc:h2:mem:scmsdb`, user `sa`, blank password).

## Tests

```bash
mvn test
```

## Notable URLs
- `/courses` list, add, edit
- `/students` list, add, edit
- `/students/joined` inner-join view between Student and Course
