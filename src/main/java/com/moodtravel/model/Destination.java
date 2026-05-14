package com.moodtravel.model;

import java.util.List;

/**
 * Destination – a non-persisted model representing an Indian travel destination.
 * Destination data is seeded in-memory via DestinationService.
 */
public class Destination {

    private String id;           // slug, e.g. "manali"
    private String name;         // "Manali"
    private String state;        // "Himachal Pradesh"
    private String description;
    private String bestTime;
    private String budgetRange;  // e.g. "₹5,000 – ₹15,000"
    private List<String> activities;
    private List<String> moods;  // moods this destination matches
    private String imageUrl;     // Unsplash URL
    private boolean hiddenGem;

    // ---- Constructors ----

    public Destination() {}

    public Destination(String id, String name, String state, String description,
                       String bestTime, String budgetRange, List<String> activities,
                       List<String> moods, String imageUrl, boolean hiddenGem) {
        this.id = id;
        this.name = name;
        this.state = state;
        this.description = description;
        this.bestTime = bestTime;
        this.budgetRange = budgetRange;
        this.activities = activities;
        this.moods = moods;
        this.imageUrl = imageUrl;
        this.hiddenGem = hiddenGem;
    }

    // ---- Getters & Setters ----

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getBestTime() { return bestTime; }
    public void setBestTime(String bestTime) { this.bestTime = bestTime; }

    public String getBudgetRange() { return budgetRange; }
    public void setBudgetRange(String budgetRange) { this.budgetRange = budgetRange; }

    public List<String> getActivities() { return activities; }
    public void setActivities(List<String> activities) { this.activities = activities; }

    public List<String> getMoods() { return moods; }
    public void setMoods(List<String> moods) { this.moods = moods; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public boolean isHiddenGem() { return hiddenGem; }
    public void setHiddenGem(boolean hiddenGem) { this.hiddenGem = hiddenGem; }
}
