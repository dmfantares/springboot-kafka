# Spring Boot with Kafka Demo

This is a demo project that demonstrates how to use Spring Boot with Apache Kafka.

## Project Structure

The project is a standard Spring Boot application with the following structure:

*   `src/main/java`: Contains the main source code.
    *   `com.dimon.springkafka`: The main package.
        *   `config`: Contains the Kafka configuration.
        *   `consumer`: Contains the Kafka message consumer.
        *   `controller`: Contains the REST controller for sending messages.
        *   `service`: Contains the message producer service.
*   `pom.xml`: The Maven project configuration file.
*   `Dockerfile`: A file to build a Docker image for the application.
*   `docker-compose.yml`: A file to run the application and Kafka using Docker Compose.

## How to Run

### Prerequisites

*   Java 21
*   Maven
*   Docker

### Using Docker Compose

The easiest way to run the application is by using Docker Compose. This will start the application and a Kafka broker.

```bash
docker-compose up -d
```

### Manually

1.  **Start Kafka:** You can use the `docker-compose.yml` file to start only Kafka:

    ```bash
    docker-compose up -d kafka
    ```
2.  **Run the application:**

    ```bash
    mvn spring-boot:run
    ```

## How to Use

Once the application is running, you can send messages to the Kafka topic by making a GET request to the `/send` endpoint.

```bash
curl "http://localhost:8080/send?message=Hello Kafka"
```

The message will be sent to the Kafka topic, and the consumer will print it to the console.

## Application Flow

The application demonstrates a simple message flow using Kafka.

1.  **Sending a Message:**
    *   A user sends a `GET` request to the `/send` endpoint with a `message` parameter.
    *   Example: `http://localhost:8080/send?message=hello`

2.  **Controller Layer:**
    *   The `MessageController` receives the request.
    *   It calls the `sendMessage` method from the `MessageProducer` service.

3.  **Producer Service:**
    *   The `MessageProducerImpl` (implementation of `MessageProducer`) uses a `KafkaTemplate` to send the message to a Kafka topic.
    *   The topic name is configured in the `application.properties` file.

4.  **Kafka Consumer:**
    *   The `KafkaConsumer` class is listening to the configured Kafka topic.
    *   When a new message arrives in the topic, the `listen` method is triggered.
    *   The consumer then prints the received message to the console.

## API Documentation (Swagger)

This project uses Swagger for API documentation. Once the application is running, you can access the Swagger UI to view and test the API endpoints.

*   **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
*   **OpenAPI Spec (JSON):** [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

## Configuration

The application can be configured using the `application.properties` file (or by setting environment variables).

| Property                | Description                   | Default Value |
| ----------------------- | ----------------------------- | ------------- |
| `kafka.bootstrap-servers` | The Kafka bootstrap servers.  | `localhost:9092` |
| `kafka.topic`             | The Kafka topic to use.       | `my-topic`    |
| `kafka.group-id`          | The Kafka consumer group ID.  | `my-group`    |
