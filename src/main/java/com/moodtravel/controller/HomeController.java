package com.moodtravel.controller;

import com.moodtravel.service.DestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controller for public-facing pages: home, destinations, and hidden gems.
 */
@Controller
public class HomeController {

    @Autowired
    private DestinationService destinationService;

    /** Landing / home page */
    @GetMapping("/")
    public String homePage(Model model) {
        // Pass featured (non-hidden-gem) destinations for preview cards
        model.addAttribute("featured",
            destinationService.getAllDestinations().stream()
                .filter(d -> !d.isHiddenGem())
                .limit(6)
                .toList()
        );
        return "index";
    }

    /** Full destinations explorer page with optional mood filter */
    @GetMapping("/destinations")
    public String destinationsPage(
            @RequestParam(required = false, defaultValue = "") String mood,
            Model model) {

        if (mood.isBlank()) {
            model.addAttribute("destinations", destinationService.getAllDestinations());
            model.addAttribute("activeMood", "all");
        } else {
            model.addAttribute("destinations", destinationService.getByMood(mood));
            model.addAttribute("activeMood", mood.toLowerCase());
        }
        return "destinations";
    }

    /** Hidden gems page */
    @GetMapping("/hidden-gems")
    public String hiddenGemsPage(Model model) {
        model.addAttribute("gems", destinationService.getHiddenGems());
        return "hidden-gems";
    }
}
