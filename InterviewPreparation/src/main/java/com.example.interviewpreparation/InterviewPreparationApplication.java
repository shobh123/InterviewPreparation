// The 'package' statement defines the namespace for this class, organizing it within the project structure.
package com.example.interviewpreparation;

// 'import' statements bring in external classes and annotations needed for this file.
import org.springframework.boot.SpringApplication; // Used to launch the Spring Boot application
import org.springframework.boot.autoconfigure.SpringBootApplication; // Annotation to mark this as a Spring Boot app

/**
 * The '@SpringBootApplication' annotation is a combination of:
 * - @Configuration: Marks this class as a source of bean definitions.
 * - @EnableAutoConfiguration: Tells Spring Boot to configure beans automatically.
 * - @ComponentScan: Tells Spring to scan for components, configurations, and services.
 * This annotation is required for most Spring Boot applications.
 */
@SpringBootApplication
public class InterviewPreparationApplication {

    /**
     * The 'main' method is the entry point for Java applications.
     * 'public' means accessible from anywhere.
     * 'static' means this method belongs to the class, not an instance.
     * 'void' means it does not return any value.
     * 'String[] args' is an array of command-line arguments.
     * 'SpringApplication.run' starts the Spring Boot application, sets up the context, and launches the embedded server.
     */
    public static void main(String[] args) {
        SpringApplication.run(InterviewPreparationApplication.class, args);
    }
}
