# Bajaj Finserv Health API Round

This is a production-ready Spring Boot application for the Bajaj Finserv Health API Round.

## Technologies Used
- Java 17
- Spring Boot 3.2.x
- Maven
- JUnit 5 / Mockito (for Testing)
- Lombok

## API Documentation

### POST `/bfhl`

**Request:**
```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

**Response:**
```json
{
  "is_success": true,
  "user_id": "anchal_modi_16092026",
  "email": "anchalmodi230886@acropolis.in",
  "roll_number": "ACROPOLIS230886",
  "odd_numbers": [
    "1"
  ],
  "even_numbers": [
    "334",
    "4"
  ],
  "alphabets": [
    "A",
    "R"
  ],
  "special_characters": [
    "$"
  ],
  "sum": "339",
  "concat_string": "Ra"
}
```

## Setup and Run Instructions

### Prerequisites
- JDK 17+
- Maven

### Run Application locally
1. Clone or download the repository.
2. Navigate to the project directory:
   ```bash
   cd bfhl-api
   ```
3. Run using Maven wrapper (or installed Maven):
   ```bash
   mvn spring-boot:run
   ```
   Or on windows:
   ```cmd
   mvnw.cmd spring-boot:run
   ```
4. The application will start on `http://localhost:8080`.

### Run Tests
```bash
mvn test
```

## Railway Deployment
This project is configured to be deployed seamlessly to Railway.
1. Create a new Railway project linked to your GitHub repo.
2. Railway will automatically detect the `pom.xml` and Java version (via `system.properties` or automatically).
3. The `Procfile` is provided (`web: java -jar target/bfhl-0.0.1-SNAPSHOT.jar`).
4. Railway will build it via `mvn clean package -DskipTests` and run it using the `Procfile`.
