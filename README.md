# Group Games

A Spring Boot application for group games.

## Prerequisites

- Java 21 or higher
- Maven 3.6+

## Project Structure

```
src/main/java/com/groupgames/
├── GroupGamesApplication.java    # Main application entry point
├── controller/                   # REST controllers
├── service/                      # Business logic
├── repository/                   # Data access layer
└── model/                        # Entity classes
```

## Running the Application

### Using Maven

```bash
./mvnw spring-boot:run
```

Or if you have Maven installed:

```bash
mvn spring-boot:run
```

### Building and Running JAR

```bash
./mvnw clean package
java -jar target/group-games-0.0.1-SNAPSHOT.jar
```

## API Endpoints

### Health Check

- **Custom Health**: `GET http://localhost:8080/api/health`
- **Actuator Health**: `GET http://localhost:8080/actuator/health`

## Testing

```bash
./mvnw test
```
