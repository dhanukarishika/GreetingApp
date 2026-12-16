# Greeting App

A Spring Boot REST API application developed as part of
the BridgeLabz Java Backend Development training program.

The application generates personalized greetings and
performs CRUD operations using Spring Data JPA and H2 Database.

## Technologies Used

- Java 17
- Spring Boot 3.5.8
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- JUnit 5
- Mockito
- Git and GitHub
- CURL

## Use Cases

| UC | Description |
|---|---|
| UC1 | Greeting Controller returning JSON for HTTP methods |
| UC2 | Service Layer and Dependency Injection |
| UC3 | Personalized Greeting using first and last name |
| UC4 | Save Greeting in Repository |
| UC5 | Find Greeting by ID |
| UC6 | List All Greetings |
| UC7 | Edit Greeting in Repository |
| UC8 | Delete Greeting from Repository |

## Branch Structure

| Branch | Description |
|---|---|
| main | Project documentation |
| develop | Integrated application |
| feature/UC1-GreetingController | REST Controller |
| feature/UC2-ServiceLayer | Service Layer |
| feature/UC3-PersonalizedGreeting | Personalized Greeting |
| feature/UC4-SaveGreeting | Database Integration |
| feature/UC5-FindGreetingById | Retrieve Greeting |
| feature/UC6-ListAllGreetings | List Greetings |
| feature/UC7-EditGreeting | Update Greeting |
| feature/UC8-DeleteGreeting | Delete Greeting |

## Project Structure

    GreetingApp/
    ├── pom.xml
    ├── .gitignore
    └── src/
        ├── main/
        │   ├── java/com/bridgelabz/greetingapp/
        │   │   ├── GreetingAppApplication.java
        │   │   ├── controller/
        │   │   │   └── GreetingController.java
        │   │   ├── dto/
        │   │   │   └── GreetingDTO.java
        │   │   ├── model/
        │   │   │   └── Greeting.java
        │   │   ├── repository/
        │   │   │   └── GreetingRepository.java
        │   │   ├── service/
        │   │   │   ├── IGreetingService.java
        │   │   │   └── GreetingService.java
        │   │   └── exception/
        │   │       └── GreetingNotFoundException.java
        │   └── resources/
        │       └── application.properties
        └── test/
            └── java/com/bridgelabz/greetingapp/service/
                └── GreetingServiceTest.java

## Application Architecture

    Client
      |
    REST Controller
      |
    Service Layer
      |
    Repository Layer
      |
    H2 Database

## REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | /greeting | Generate greeting |
| POST | /greeting | Save greeting |
| GET | /greeting/{id} | Find greeting by ID |
| GET | /greeting/all | List all greetings |
| PUT | /greeting/{id} | Update greeting |
| DELETE | /greeting/{id} | Delete greeting |

The original PUT and DELETE endpoints without an ID
are retained as UC1 demonstrations.

## Getting Started

Clone the repository and switch to develop:

    git clone https://github.com/dhanukarishika/GreetingApp.git
    cd GreetingApp
    git switch develop

Build the application:

    mvn clean package

Run the application:

    mvn spring-boot:run

Base URL: http://localhost:8080/greeting

## CURL Examples

Default greeting:

    curl http://localhost:8080/greeting

Personalized greeting:

    curl "http://localhost:8080/greeting?firstName=Rishika&lastName=Dhanuka"

Save greeting:

    curl -X POST http://localhost:8080/greeting \
    -H "Content-Type: application/json" \
    -d '{"firstName":"Rishika","lastName":"Dhanuka"}'

Find greeting:

    curl http://localhost:8080/greeting/1

List all greetings:

    curl http://localhost:8080/greeting/all

Update greeting:

    curl -X PUT http://localhost:8080/greeting/1 \
    -H "Content-Type: application/json" \
    -d '{"firstName":"Rishika"}'

Delete greeting:

    curl -X DELETE http://localhost:8080/greeting/1

Replace ID 1 with an existing greeting ID when necessary.

## Database Configuration

The application uses a file-based H2 database.

- Console: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:file:./data/greetingdb
- Username: sa
- Password: Leave blank

The database configuration is intended for local development.

## Exception Handling

Requests for nonexistent greeting IDs return
HTTP 404 Not Found.

## Automated Testing

The project includes 11 service-layer unit tests
using JUnit 5 and Mockito.

Run tests using:

    mvn clean test

## Git Workflow

Each use case is implemented in a separate feature branch
and merged into the develop branch.

## Author

**Rishika Dhanuka**

BridgeLabz Java Backend Development
