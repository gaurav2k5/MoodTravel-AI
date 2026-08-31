package com.moodtravel.controller;

import com.moodtravel.model.User;
import com.moodtravel.service.DestinationService;
import com.moodtravel.service.TripService;
import com.moodtravel.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Handles the Trip Planner page – generates and saves itineraries.
 */
@Controller
@RequestMapping("/planner")
public class PlannerController {

    @Autowired
    private TripService tripService;

    @Autowired
    private DestinationService destinationService;

    @Autowired
    private UserService userService;

    /** Display the planner form (optionally pre-filled with a destination) */
    @GetMapping
    public String plannerPage(
            @RequestParam(required = false) String destination,
            @RequestParam(required = false) String mood,
            Model model) {

        model.addAttribute("destinations", destinationService.getAllDestinations());
        model.addAttribute("preselectedDestination", destination != null ? destination : "");
        model.addAttribute("preselectedMood", mood != null ? mood : "");
        return "planner";
    }

    /** Handle itinerary generation form submission */
    @PostMapping("/generate")
    public String generateItinerary(
            @RequestParam String destination,
            @RequestParam int days,
            @RequestParam String budget,
            @RequestParam(required = false, defaultValue = "") String mood,
            @RequestParam(required = false, defaultValue = "false") boolean save,
            @AuthenticationPrincipal UserDetails currentUser,
            RedirectAttributes redirectAttributes,
            Model model) {

        // Clamp days to sane range
        int finalDays = Math.max(1, Math.min(days, 21));

        String itinerary = tripService.generateItinerary(destination, finalDays, budget, mood);

        model.addAttribute("destinations", destinationService.getAllDestinations());
        model.addAttribute("generatedItinerary", itinerary);
        model.addAttribute("selectedDestination", destination);
        model.addAttribute("selectedDays", finalDays);
        model.addAttribute("selectedBudget", budget);
        model.addAttribute("selectedMood", mood);
        model.addAttribute("preselectedDestination", destination);
        model.addAttribute("preselectedMood", mood);

        // If user is logged in and chose to save
        if (save && currentUser != null) {
            userService.findByEmail(currentUser.getUsername()).ifPresent(user -> {
                tripService.saveTrip(user, destination, finalDays, budget, itinerary, mood);
                model.addAttribute("savedMessage", "✅ Trip saved to your dashboard!");
            });
        }

        return "planner";
    }
}
