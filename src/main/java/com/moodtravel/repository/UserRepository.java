package com.moodtravel.repository;

import com.moodtravel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA repository for User entity
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /** Find a user by email address (used for login) */
    Optional<User> findByEmail(String email);

    /** Check whether an email is already registered */
    boolean existsByEmail(String email);
}
