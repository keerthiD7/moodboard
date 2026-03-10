package com.moodboard.moodboard_backend.Repository;

import com.moodboard.moodboard_backend.model.Comment;
import com.moodboard.moodboard_backend.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CommentRepository
        extends JpaRepository<Comment, Long> {

    // Get all comments of a post
    List<Comment> findByPostOrderByCreatedAtDesc(Post post);

}
