/**
 * The main entry point for the Spring Kafka application.
 */
package com.dimon.springkafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The main class for the Spring Boot application.
 */
@SpringBootApplication
public class SpringKafkaApplication {

	/**
	 * The main method that starts the Spring Boot application.
	 *
	 * @param args The command line arguments.
	 */
	public static void main(String[] args) {
		SpringApplication.run(SpringKafkaApplication.class, args);
	}

}
