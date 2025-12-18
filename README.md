# Streamquest

Small Spring Boot demo project that exposes a simple `Book` API and uses an in-memory H2 database.

## What I changed

- Added a logging dependency to `pom.xml` to fix a runtime error for `org.apache.commons.logging.LogFactory`:
  - `commons-logging:commons-logging:1.2`

- Added a JPA `Book` entity and controller endpoints under `/books`.

## Available endpoints (BookController)

- `POST /books` — create a book. JSON body fields:
  - `title` (string)
  - `author` (string)
  - `publicationYear` (number)

- `GET /books` — returns a JSON array with all books.

## Run the app

Build and run from the project root:

```bash
./mvnw -DskipTests package
./mvnw spring-boot:run
```

The app runs on port 8080 by default.

## Test with curl

Add a book:

```bash
curl -i -X POST http://localhost:8080/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Clean Code","author":"Robert C. Martin","publicationYear":2008}'
```

Get all books:

```bash
curl http://localhost:8080/books
```

## H2 Console (optional)

If the H2 console is enabled in `application.properties`, you can visit:

```
http://localhost:8080/h2-console
```

JDBC URL: `jdbc:h2:mem:testdb` — username `SA` (no password by default in this project).
