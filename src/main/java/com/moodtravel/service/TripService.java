package com.moodtravel.service;

import com.moodtravel.model.Destination;
import com.moodtravel.model.Trip;
import com.moodtravel.model.User;
import com.moodtravel.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Business logic for trip planning and itinerary generation.
 * Generates rich, day-by-day itineraries for any Indian destination.
 */
@Service
public class TripService {

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private DestinationService destinationService;

    @Autowired
    private AiService aiService;

    /**
     * Retrieve all saved trips for a user.
     */
    public List<Trip> getUserTrips(User user) {
        return tripRepository.findByUserOrderByCreatedAtDesc(user);
    }

    /**
     * Save a planned trip to the database.
     */
    public Trip saveTrip(User user, String destination, int days, String budget,
                         String itinerary, String mood) {
        Trip trip = new Trip(user, destination, days, budget, itinerary, mood);
        return tripRepository.save(trip);
    }

    /**
     * Delete a trip by id (only if it belongs to the user).
     */
    public boolean deleteTrip(Long tripId, User user) {
        return tripRepository.findById(tripId).map(t -> {
            if (t.getUser().getId().equals(user.getId())) {
                tripRepository.delete(t);
                return true;
            }
            return false;
        }).orElse(false);
    }

    /**
     * Generate a detailed day-by-day itinerary for any Indian destination.
     * Itinerary adapts to budget level and trip duration.
     *
     * @param destinationName destination string (e.g. "Manali")
     * @param days            number of travel days
     * @param budget          LOW / MEDIUM / HIGH
     * @return HTML-friendly itinerary string
     */
    public String generateItinerary(String destinationName, int days, String budget, String mood) {
        // Try calling the AI API first
        String aiGeneratedItinerary = aiService.generateTripItinerary(destinationName, days, budget, mood);
        
        if (aiGeneratedItinerary != null && !aiGeneratedItinerary.trim().isEmpty()) {
            return aiGeneratedItinerary;
        }

        System.out.println("AI Generation failed or API key not set. Falling back to static itinerary.");

        // Find matching destination data, fallback to generic if not found
        Optional<Destination> destOpt = destinationService.getAllDestinations().stream()
                .filter(d -> d.getName().equalsIgnoreCase(destinationName)
                          || d.getId().equalsIgnoreCase(destinationName))
                .findFirst();

        if (destOpt.isPresent()) {
            return generateFromDestination(destOpt.get(), days, budget);
        }
        return generateGenericItinerary(destinationName, days, budget);
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /** Generate itinerary using curated destination data */
    private String generateFromDestination(Destination dest, int days, String budget) {
        List<String> activities = new ArrayList<>(dest.getActivities());
        Collections.shuffle(activities, new Random(42)); // deterministic shuffle

        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(days).append("-Day ").append(dest.getName())
          .append(" Itinerary (").append(budget).append(" Budget) ===\n\n");

        // Budget tips
        sb.append("📍 Location: ").append(dest.getName())
          .append(", ").append(dest.getState()).append("\n");
        sb.append("💰 Estimated Budget: ").append(dest.getBudgetRange())
          .append(" per person\n");
        sb.append("📅 Best Time: ").append(dest.getBestTime()).append("\n\n");

        // Generate days
        for (int day = 1; day <= days; day++) {
            sb.append("─────────────────────────────────\n");
            sb.append("Day ").append(day).append(": ");

            String morning = pickActivity(activities, (day - 1) * 3);
            String afternoon = pickActivity(activities, (day - 1) * 3 + 1);
            String evening = pickActivity(activities, (day - 1) * 3 + 2);

            sb.append(getDayTitle(dest.getName(), day)).append("\n");
            sb.append("  🌅 Morning: ").append(morning).append("\n");
            sb.append("  ☀️  Afternoon: ").append(afternoon).append("\n");
            sb.append("  🌙 Evening: ").append(getEveningActivity(dest.getName(), budget)).append("\n");

            if ("HIGH".equalsIgnoreCase(budget)) {
                sb.append("  🏨 Stay: Luxury resort / heritage hotel\n");
            } else if ("MEDIUM".equalsIgnoreCase(budget)) {
                sb.append("  🏨 Stay: Comfortable guesthouse / boutique hotel\n");
            } else {
                sb.append("  🏨 Stay: Budget hostel / homestay\n");
            }
            sb.append("\n");
        }

        sb.append("─────────────────────────────────\n");
        sb.append("✈️  Travel Tips:\n");
        sb.append("  • Book accommodation 2-3 weeks in advance during peak season\n");
        sb.append("  • Carry cash – many local vendors don't accept cards\n");
        sb.append("  • Respect local customs and dress codes at religious sites\n");
        sb.append("  • Try the local cuisine for an authentic experience\n");

        return sb.toString();
    }

    /** Fallback generic itinerary when destination is not in catalogue */
    private String generateGenericItinerary(String destination, int days, String budget) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(days).append("-Day ").append(destination)
          .append(" Itinerary (").append(budget).append(" Budget) ===\n\n");

        for (int day = 1; day <= days; day++) {
            sb.append("─────────────────────────────────\n");
            sb.append("Day ").append(day).append(": Explore ").append(destination).append("\n");
            sb.append("  🌅 Morning: Arrive and check in, explore the local market\n");
            sb.append("  ☀️  Afternoon: Visit top attractions and landmarks\n");
            sb.append("  🌙 Evening: Local dinner and cultural show\n");
            sb.append("  🏨 Stay: ").append(getBudgetHotel(budget)).append("\n\n");
        }

        sb.append("─────────────────────────────────\n");
        sb.append("✈️  Travel Tips for ").append(destination).append(":\n");
        sb.append("  • Plan ahead and book accommodation in advance\n");
        sb.append("  • Hire a local guide for the best experience\n");
        sb.append("  • Try street food for authentic local flavours\n");

        return sb.toString();
    }

    private String pickActivity(List<String> activities, int index) {
        if (activities.isEmpty()) return "Explore the local area";
        return activities.get(index % activities.size());
    }

    private String getDayTitle(String dest, int day) {
        Map<String, List<String>> titles = new HashMap<>();
        titles.put("Manali", List.of("Arrival & Old Manali Exploration", "Solang Valley Adventures", "Rohtang Pass Day Trip", "Hadimba Temple & Vashisht Village", "Lazy Riverside Day"));
        titles.put("Leh Ladakh", List.of("Arrival & Acclimatisation", "Monastery Circuit", "Pangong Lake Day Trip", "Nubra Valley via Khardung La", "Local Market & Departure"));
        titles.put("Goa", List.of("North Goa Beaches", "Heritage & Nightlife", "South Goa Serenity", "Water Sports Day", "Flea Market & Sunset Cruise"));
        titles.put("Kerala Backwaters", List.of("Houseboat Check-In & Cruise", "Village Walks & Sunrise", "Ayurveda Spa Day", "Kumarakom Bird Sanctuary", "Alleppey Exploration"));
        titles.put("Udaipur", List.of("Lake Pichola Arrival", "City Palace & Old City", "Day Trip to Chittorgarh", "Saheliyon ki Bari & Sunset", "Craft Bazaar & Departure"));

        List<String> destTitles = titles.getOrDefault(dest, List.of(
            "Arrival & Local Exploration", "Main Attractions", "Day Trip", "Cultural Immersion", "Leisure & Shopping"
        ));
        return destTitles.get((day - 1) % destTitles.size());
    }

    private String getEveningActivity(String dest, String budget) {
        if ("HIGH".equalsIgnoreCase(budget)) {
            return "Fine dining with local cuisine, rooftop bar";
        } else if ("MEDIUM".equalsIgnoreCase(budget)) {
            return "Dinner at a local restaurant, evening walk";
        } else {
            return "Street food exploration, chai at a local stall";
        }
    }

    private String getBudgetHotel(String budget) {
        return switch (budget.toUpperCase()) {
            case "HIGH"   -> "5-star luxury resort";
            case "MEDIUM" -> "3-star boutique hotel";
            default       -> "Budget guesthouse / hostel";
        };
    }
}
