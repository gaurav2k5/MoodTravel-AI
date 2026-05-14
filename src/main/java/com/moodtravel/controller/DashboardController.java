package com.moodtravel.controller;

import com.moodtravel.model.User;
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
 * Controller for the logged-in user's personal dashboard.
 */
@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private TripService tripService;

    @Autowired
    private UserService userService;

    /** Load the user dashboard with their saved trips */
    @GetMapping
    public String dashboardPage(
            @AuthenticationPrincipal UserDetails currentUser,
            Model model) {

        userService.findByEmail(currentUser.getUsername()).ifPresent(user -> {
            model.addAttribute("user", user);
            model.addAttribute("trips", tripService.getUserTrips(user));
            model.addAttribute("tripCount", tripService.getUserTrips(user).size());
        });

        return "dashboard";
    }

    /** Delete a saved trip */
    @PostMapping("/delete-trip/{id}")
    public String deleteTrip(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails currentUser,
            RedirectAttributes redirectAttributes) {

        userService.findByEmail(currentUser.getUsername()).ifPresent(user -> {
            boolean deleted = tripService.deleteTrip(id, user);
            if (deleted) {
                redirectAttributes.addFlashAttribute("success", "Trip deleted successfully.");
            } else {
                redirectAttributes.addFlashAttribute("error", "Could not delete trip.");
            }
        });

        return "redirect:/dashboard";
    }
}
