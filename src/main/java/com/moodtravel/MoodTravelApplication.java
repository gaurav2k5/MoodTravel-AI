package com.moodtravel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * MoodTravel India - Main Application Entry Point
 * AI-powered travel planner for Indian destinations
 */
@SpringBootApplication
public class MoodTravelApplication {

    public static void main(String[] args) {
        SpringApplication.run(MoodTravelApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  MoodTravel India is running!");
        System.out.println("  Visit: http://localhost:8080");
        System.out.println("  H2 Console: http://localhost:8080/h2-console");
        System.out.println("========================================\n");
    }
}
