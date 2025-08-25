/**
 * This package contains the service classes for the Spring Kafka application.
 */
package com.dimon.springkafka.service;

/**
 * This interface defines the contract for a message producer.
 */
public interface MessageProducer {

    /**
     * Sends a message to the specified topic.
     *
     * @param topic   The topic to send the message to.
     * @param message The message to send.
     */
    void sendMessage(String topic, String message);
}
