package com.moodboard.moodboard_backend.Repository;

import com.moodboard.moodboard_backend.model.Mood;
import com.moodboard.moodboard_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MoodRepository extends JpaRepository<Mood, Long> {

    // Get all moods of one user
    List<Mood> findByUserOrderByCreatedAtDesc(User user);

    // Get all anonymous moods for community
    List<Mood> findByIsAnonymousTrueOrderByCreatedAtDesc();

}