package com.moodtravel.config;

import com.moodtravel.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Runs on application startup to seed demo users.
 * Useful for quick testing without manual registration.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) {
        // Create a demo user if it doesn't exist
        try {
            userService.registerUser("Demo Traveller", "demo@moodtravel.in", "demo123");
            System.out.println("✅ Demo user created: demo@moodtravel.in / demo123");
        } catch (IllegalArgumentException e) {
            // Already exists – ignore
        }

        try {
            userService.registerUser("Priya Sharma", "priya@moodtravel.in", "priya123");
            System.out.println("✅ Demo user created: priya@moodtravel.in / priya123");
        } catch (IllegalArgumentException e) {
            // Already exists – ignore
        }

        System.out.println("\n🇮🇳 MoodTravel India ready at http://localhost:8080");
        System.out.println("   Demo Login → demo@moodtravel.in / demo123\n");
    }
}
