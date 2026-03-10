package com.moodboard.moodboard_backend.Repository;

import com.moodboard.moodboard_backend.model.Post;
import com.moodboard.moodboard_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // Get all posts newest first
    List<Post> findAllByOrderByCreatedAtDesc();

    // Get all posts of one user
    List<Post> findByUserOrderByCreatedAtDesc(User user);

    // Get all anonymous posts
    List<Post> findByIsAnonymousTrueOrderByCreatedAtDesc();

    // Get posts by mood tag
    List<Post> findByMoodTagOrderByCreatedAtDesc(String moodTag);

}
