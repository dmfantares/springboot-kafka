/**
 * This package contains the controller classes for the Spring Kafka application.
 */
package com.dimon.springkafka.controller;

import com.dimon.springkafka.service.MessageProducer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * This class is a REST controller that exposes an endpoint for sending messages to Kafka.
 */
@RestController
@Tag(name = "Messaging", description = "Endpoints for sending messages to Kafka")
public class MessageController {

    @Autowired
    private MessageProducer messageProducer;

    @Value("${kafka.topic}")
    private String topic;

    /**
     * Sends a message to the configured Kafka topic.
     *
     * @param message The message to send.
     * @return A confirmation message.
     */
    @GetMapping("/send")
    @Operation(summary = "Send a message to Kafka", description = "Sends a message to the configured Kafka topic.")
    public String sendMessage(@Parameter(description = "The message to send") @RequestParam("message") String message) {
        messageProducer.sendMessage(topic, message);
        return "Message sent to Kafka topic: " + topic;
    }
}
