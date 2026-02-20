# DecisionsLog

DecisionsLog is a Java 21 console application designed to record, manage, and search through project decisions or architectural decision records (ADRs). It is built with a multi-module Maven architecture separating the core domain logic from the Command Line Interface (CLI).

## Architecture

The project is structured into two main Maven modules:

1. **DecisionsLog-core**: Contains the core domain models, business service logic, and SQLite database repository implementation.
2. **DecisionsLog-cli**: Contains the terminal user interface, input parsing, menus, and the main executable application.

## Technologies Used

- **Java 21**
- **Maven** for dependency management and build lifecycle.
- **SQLite JDBC** for local persistence (`target/db/decisions.db`).
- **JUnit 5 & AssertJ** for standard unit testing.

## Features

The interactive CLI supports the following operations:
- **List Decisions**: View all recorded decisions.
- **Get Decision Details**: Retrieve comprehensive information about a specific decision by ID.
- **Create Decision**: Add a new decision specifying details such as person responsible, importance level, tags, and description.
- **Delete Decision**: Remove an existing decision from the log.
- **Search Decisions**: Search and filter decisions based on specific textual criteria or tags.

## Domain Structure
The core domain model, `Decision`, is composed of:
- `id`: Unique identifier.
- `date`: Timestamp of the decision.
- `person`: The author or responsible person.
- `importanceLevel`: The significance or impact of the decision.
- `tags`: An aggregation of relevant descriptive tags.
- `description`: Detailed explanation or context of the decision.

## Getting Started

### Prerequisites
- JDK 21 or higher
- Maven 3.6+

### Building the Project
To compile the project and build the fat, executable JAR file (including all dependencies), execute the following from the root directory:

```bash
mvn clean package
```

This commands utilises the `maven-assembly-plugin` to package everything into an executable JAR within the `DecisionsLog-cli/target/` directory.

### Running the Application

After building, you can start the application using:

```bash
java -jar DecisionsLog-cli/target/DecisionsLog-cli-1.0-SNAPSHOT-jar-with-dependencies.jar
```
Or simply by running the `Main` class directly from inside your IDE (`DecisionsLog-cli/src/main/java/Main.java`).
