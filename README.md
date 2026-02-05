# cat-api

Super simple experiment in Java using Quarkus. Wrapper of CAAS (cats-as-a-service)

`links.txt` includes a list of links I used as reference when doing this experiment.

## Prerequisites

- Java 21 or later
- Gradle (or use the wrapper in the repository)

## Building

To build the project:
```bash
./gradlew build
```

## Running

### Development mode

You can run the application in dev mode with live reload (changes apply in real-time):

```bash
./gradlew quarkusDev
```

The application will be available at http://localhost:8080

### Production mode

Running the application:

```bash
java -jar build/quarkus-app/quarkus-run.jar
```