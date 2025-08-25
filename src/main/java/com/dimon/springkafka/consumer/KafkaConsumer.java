/**
 * This package contains the consumer classes for the Spring Kafka application.
 */
package com.dimon.springkafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.CountDownLatch;

/**
 * This class is a Kafka consumer that listens for messages on a specific topic.
 */
@Component
public class KafkaConsumer {

    private String lastMessage;
    private CountDownLatch latch = new CountDownLatch(1);

    /**
     * Listens for messages on the configured Kafka topic.
     *
     * @param message The message received from the Kafka topic.
     */
    @KafkaListener(topics = "${kafka.topic}", groupId = "group_id")
    public void listen(String message) {
        System.out.println("Received message: " + message);
        lastMessage = message;
        latch.countDown();
    }

    /**
     * Returns the last message received by the consumer.
     *
     * @return The last message received.
     */
    public String getLastMessage() {
        return lastMessage;
    }

    /**
     * Returns the latch used for testing.
     *
     * @return The latch.
     */
    public CountDownLatch getLatch() {
        return latch;
    }
}
