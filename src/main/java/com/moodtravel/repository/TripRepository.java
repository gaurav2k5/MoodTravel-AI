package com.moodtravel.repository;

import com.moodtravel.model.Trip;
import com.moodtravel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JPA repository for Trip entity
 */
@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {

    /** Retrieve all trips belonging to a specific user, newest first */
    List<Trip> findByUserOrderByCreatedAtDesc(User user);

    /** Count trips saved by a user */
    long countByUser(User user);
}
