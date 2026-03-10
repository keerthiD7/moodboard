package com.moodboard.moodboard_backend.service;

import com.moodboard.moodboard_backend.model.Comment;
import com.moodboard.moodboard_backend.model.Post;
import com.moodboard.moodboard_backend.Repository.CommentRepository;
import com.moodboard.moodboard_backend.Repository.PostRepository;
import com.moodboard.moodboard_backend.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserRepository userRepository;

    // Create post
    public String createPost(Long userId, Post post) {
        var user = userRepository.findById(userId);
        if (user.isEmpty()) {
            return "User not found!";
        }
        post.setUser(user.get());
        postRepository.save(post);
        return "Post created successfully!";
    }

    // Get all posts
    public List<Post> getAllPosts() {
        return postRepository.findAllByOrderByCreatedAtDesc();
    }

    // Get posts by user
    public List<Post> getUserPosts(Long userId) {
        var user = userRepository.findById(userId);
        return postRepository.findByUserOrderByCreatedAtDesc(
                user.get());
    }

    // Like a post
    public String likePost(Long postId) {
        var post = postRepository.findById(postId);
        if (post.isEmpty()) {
            return "Post not found!";
        }
        post.get().setLikes(post.get().getLikes() + 1);
        postRepository.save(post.get());
        return "Post liked!";
    }

    // Add comment
    public String addComment(Long postId,
                             Long userId,
                             Comment comment) {
        var post = postRepository.findById(postId);
        var user = userRepository.findById(userId);

        if (post.isEmpty()) return "Post not found!";
        if (user.isEmpty()) return "User not found!";

        comment.setPost(post.get());
        comment.setUser(user.get());
        commentRepository.save(comment);
        return "Comment added!";
    }

    // Get comments of a post
    public List<Comment> getComments(Long postId) {
        var post = postRepository.findById(postId);
        return commentRepository.findByPostOrderByCreatedAtDesc(
                post.get());
    }
}
