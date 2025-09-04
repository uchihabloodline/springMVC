# Spring Boot Event Ticketing System

## Overview

This project is a Spring Boot application that provides a RESTful API for managing events, registrations, and ticketing. It allows users to create and manage events, register attendees, and handle ticket issuance.

## Features

- **Event Management**: Create, retrieve, and manage events with organizer and venue information
- **Product Management**: Manage products (tickets) associated with events
- **Registration System**: Register attendees for events and issue unique ticket codes
- **RESTful API**: Full API for all operations with proper validation and error handling
- **MongoDB Integration**: Data persistence using MongoDB (containerized with Docker)

## Tech Stack

- **Java 16+**
- **Spring Boot**: Core framework for building the application
- **Spring Web**: For building RESTful APIs
- **Spring Validation**: For input validation
- **MongoDB**: For data persistence
- **Docker**: For containerization of MongoDB

## Project Structure

```
springboot/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── pluralsight/
│   │   │           └── springboot/
│   │   │               ├── tickets/
│   │   │               │   ├── events/
│   │   │               │   │   ├── Event.java
│   │   │               │   │   ├── EventController.java
│   │   │               │   │   ├── EventRepository.java
│   │   │               │   │   ├── Organizer.java
│   │   │               │   │   ├── OrganizerRepository.java
│   │   │               │   │   ├── Product.java
│   │   │               │   │   ├── ProductRepository.java
│   │   │               │   │   ├── RegistrationController.java
│   │   │               │   │   ├── Venue.java
│   │   │               │   │   ├── VenueRepository.java
│   │   │               │   │   └── ControllerExceptionHandler.java
│   │   │               │   └── registration/
│   │   │               │       ├── Registration.java
│   │   │               │       └── RegistrationRepository.java
│   │   │               ├── docker-compose.yml
│   │   │               └── SpringMvcApplication.java
│   │   └── resources/
│   └── test/
│       └── java/
└── pom.xml
```

## API Endpoints

### Events

- `GET /organizers` - Get all organizers
- `GET /events?organizerId={id}` - Get events by organizer ID
- `GET /events/{id}` - Get event by ID
- `GET /products/{eventId}` - Get product by event ID

### Registrations

- `POST /registrations` - Create a new registration
- `GET /registrations/{ticketCode}` - Get registration by ticket code
- `PUT /registrations` - Update an existing registration
- `DELETE /registrations/{ticketCode}` - Delete a registration by ticket code

## Data Models

### Event
```java
record Event (
    int id,
    String name,
    Organizer organizer,
    Venue venue,
    LocalDate startDate,
    LocalDate endDate
)
```

### Product
```java
record Product(
    int id,
    int eventId,
    String name,
    String description,
    BigDecimal price
)
```

### Registration
```java
record Registration(
    int id,
    Integer productId,
    String ticketCode,
    String attendeeName
)
```

## Setup and Running

### Prerequisites

- Java 16 or higher
- Maven
- Docker and Docker Compose

### Running MongoDB

The application uses MongoDB for data persistence. A Docker Compose file is provided to easily spin up a MongoDB instance:

```bash
cd /Users/4779296/Downloads/springboot/src/main/java/com/pluralsight/springboot
docker-compose up -d
```

### Building and Running the Application

```bash
# Navigate to the project root
cd /Users/4779296/Downloads/springboot

# Build the project
./mvnw clean package

# Run the application
./mvnw spring-boot:run
```

The application will start on port 8080 by default.

## Development

### Adding Dependencies

To add new dependencies, modify the `pom.xml` file. For example, to add Spring Validation:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

### Error Handling

The application includes a global exception handler (`ControllerExceptionHandler`) that converts exceptions to appropriate HTTP responses:

```java
@RestControllerAdvice
public class ControllerExceptionHandler {
    @ExceptionHandler(NoSuchElementException.class)
    public ErrorResponse notFound(NoSuchElementException ex) {
        return ErrorResponse.create(ex, HttpStatus.NOT_FOUND, ex.getMessage());
    }
}
```

## License

This project is licensed under the MIT License - see the LICENSE file for details.
