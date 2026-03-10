package com.moodboard.moodboard_backend.Repository;

import com.moodboard.moodboard_backend.model.Journal;
import com.moodboard.moodboard_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JournalRepository
        extends JpaRepository<Journal, Long> {

    // Get all journals of a user newest first
    List<Journal> findByUserOrderByCreatedAtDesc(User user);

    // Search journals by title
    List<Journal> findByUserAndTitleContaining(
            User user, String keyword);

    // Get journals by mood tag
    List<Journal> findByUserAndMoodTag(
            User user, String moodTag);
}
