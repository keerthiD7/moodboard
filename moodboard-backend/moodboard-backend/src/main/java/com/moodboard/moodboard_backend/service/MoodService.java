package com.moodboard.moodboard_backend.service;

import com.moodboard.moodboard_backend.model.Mood;
import com.moodboard.moodboard_backend.model.User;
import com.moodboard.moodboard_backend.Repository.MoodRepository;
import com.moodboard.moodboard_backend.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MoodService {

    @Autowired
    private MoodRepository moodRepository;

    @Autowired
    private UserRepository userRepository;

    // Save mood checkin
    public String checkIn(Long userId, Mood mood) {

        // Find user by id
        Optional<User> user = userRepository.findById(userId);

        // If user not found
        if (user.isEmpty()) {
            return "User not found!";
        }

        // Set user to mood
        mood.setUser(user.get());

        // Save mood
        moodRepository.save(mood);
        return "Mood saved successfully!";
    }

    // Get mood history of a user
    public List<Mood> getMoodHistory(Long userId) {

        // Find user by id
        Optional<User> user = userRepository.findById(userId);

        // If user not found return empty list
        if (user.isEmpty()) {
            return List.of();
        }

        // Return all moods of this user
        return moodRepository.findByUserOrderByCreatedAtDesc(user.get());
    }

    // Get all anonymous moods for community
    public List<Mood> getCommunityMoods() {
        return moodRepository.findByIsAnonymousTrueOrderByCreatedAtDesc();
    }
}
