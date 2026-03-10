package com.moodboard.moodboard_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "post_id")
    @JsonIgnore                    // ← ADD THIS
    private Post post;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore                    // ← ADD THIS (hides user object from comment)
    private User user;

    @Column(nullable = false)
    private String content;

    private Boolean isAnonymous = true;

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}