package com.example.JSONPlaceHolder01.controller;

import com.example.JSONPlaceHolder01.service.UserService;
import com.example.JSONPlaceHolder01.model.Comment;
import com.example.JSONPlaceHolder01.model.PostWithCommentCount;
// import com.example.JSONPlaceHolder01.model.User;
// import com.example.JSONPlaceHolder01.model.PostWithCommentCount;
// import com.example.JSONPlaceHolder01.model.Comment;
import com.example.JSONPlaceHolder01.model.UserWithPostCount;

import java.util.Arrays;
// import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController// Tells Spring this class handles incoming REST requests
@RequestMapping("/api") // Sets the base path for all endpoints in this controller
public class ContentController {
    private final UserService userService;

    public ContentController(UserService userService){
        this.userService = userService;
    }

    // Endpoint 1: List Users with Post Count
    @GetMapping("/users")
    public List<UserWithPostCount> getAllUsers(){
        return userService.getUsersWithPostCount();
    }

    // Endpoint 2: Lists posts with comment count for a specific user
    @GetMapping("/users/{userId}/posts")
    public List<PostWithCommentCount> getPostsWithCommentCountByUserId(@PathVariable int userId){
        return userService.getPostsWithCommentCountByUserId(userId);
    }

    // Endpoint 3: Comments for a post 
    @GetMapping("/posts/{postId}/comments")
    public List<Comment> getCommentsByPostId(@PathVariable int postId) {
        return Arrays.asList(userService.getCommentsByPostId(postId));
    }
}
