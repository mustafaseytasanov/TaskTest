package ru.project.wallets;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

/**
 * Class TaskTestApplication.
 * @author Mustafa
 * @version 1.0.
 */
@SpringBootApplication
@EnableRetry
public class TaskTestApplication {

    /**
     * Main method.
     * @param args command line args.
     */
	public static void main(String[] args) {
		SpringApplication.run(TaskTestApplication.class, args);
	}

}
