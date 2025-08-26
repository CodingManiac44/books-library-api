# Library API (Java 17 + Spring Boot)

Implements the take-home assessment: simple library system.

## How to Run (Dev / H2)

```bash
# from project root
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
# or with Maven installed:
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## Endpoints

- `POST /api/borrowers` — create borrower
  ```json
  { "name": "Alice", "email": "alice@example.com" }
  ```

- `POST /api/books` — register a book (each call creates one copy with its own ID)
  ```json
  { "isbn": "9780134685991", "title": "Effective Java", "author": "Joshua Bloch" }
  ```

- `GET /api/books` — list all books (availability included)

- `POST /api/books/borrow/{borrowerId}/{bookId}` — borrow a specific book copy by ID

- `POST /api/books/return/{borrowerId}/{bookId}` — return a borrowed book

### Rules enforced
- Multiple copies with the same ISBN are allowed (each has a unique `id`).
- A book (by `id`) can only be borrowed by one borrower at a time.
- Validation + error handling provided via `@ControllerAdvice`.

## Database Choice
- **Dev:** H2 in-memory for speed and easy bootstrapping.
- **Prod:** Postgres (robust relational DB, transactions, constraints). Switch via Spring profile.

## Docker (Postgres)
Run Postgres locally:
```bash
docker compose up -d
# then run the app with profile=prod
```

## Testing
Basic unit tests can be added under `src/test/java` (left minimal for brevity).

## 12-Factor/Config
- Config via `application.yml` profiles.
- Declarative Docker/Compose files included.
- CI via GitHub Actions (build + tests).
