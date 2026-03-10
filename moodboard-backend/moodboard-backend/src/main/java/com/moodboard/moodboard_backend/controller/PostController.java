package com.moodboard.moodboard_backend.controller;


import com.moodboard.moodboard_backend.model.Comment;
import com.moodboard.moodboard_backend.model.Post;
import com.moodboard.moodboard_backend.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "*")
public class PostController {

    @Autowired
    private PostService postService;

    // CREATE POST API
    @PostMapping("/create/{userId}")
    public String createPost(@PathVariable Long userId,
                             @RequestBody Post post) {
        return postService.createPost(userId, post);
    }

    // GET ALL POSTS API
    @GetMapping("/all")
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }

    // GET USER POSTS API
    @GetMapping("/user/{userId}")
    public List<Post> getUserPosts(@PathVariable Long userId) {
        return postService.getUserPosts(userId);
    }

    // LIKE POST API
    @PutMapping("/like/{postId}")
    public String likePost(@PathVariable Long postId) {
        return postService.likePost(postId);
    }

    // ADD COMMENT API
    @PostMapping("/{postId}/comment/{userId}")
    public String addComment(@PathVariable Long postId,
                             @PathVariable Long userId,
                             @RequestBody Comment comment) {
        return postService.addComment(postId, userId, comment);
    }

    // GET COMMENTS API
    @GetMapping("/{postId}/comments")
    public List<Comment> getComments(@PathVariable Long postId) {
        return postService.getComments(postId);
    }
}
