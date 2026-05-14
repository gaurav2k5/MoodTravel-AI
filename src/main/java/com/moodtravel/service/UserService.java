package com.moodtravel.service;

import com.moodtravel.model.User;
import com.moodtravel.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Business logic for User registration and retrieval.
 */
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Register a new user after validating uniqueness and encoding password.
     *
     * @param fullName display name
     * @param email    unique email address
     * @param password raw password (will be BCrypt-encoded)
     * @return saved User entity
     * @throws IllegalArgumentException if email is already taken
     */
    public User registerUser(String fullName, String email, String password) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("An account with this email already exists.");
        }
        String encoded = passwordEncoder.encode(password);
        User user = new User(fullName, email, encoded);
        return userRepository.save(user);
    }

    /**
     * Find a user by email (used by controllers to get the entity).
     */
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
