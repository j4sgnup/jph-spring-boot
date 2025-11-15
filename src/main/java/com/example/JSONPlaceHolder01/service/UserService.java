package com.example.JSONPlaceHolder01.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;


import com.example.JSONPlaceHolder01.model.User;
import com.example.JSONPlaceHolder01.model.Comment;
import com.example.JSONPlaceHolder01.model.Post;
import com.example.JSONPlaceHolder01.model.PostWithCommentCount;
import com.example.JSONPlaceHolder01.model.UserWithPostCount;

@Service
public class UserService {
    private final RestClient restClient;

    public UserService(@Value("${posts.url}") String postsUrl, RestClient.Builder restBuilder) {
        System.out.println("[POSTS BASE URL] " + postsUrl);
        this.restClient = restBuilder.baseUrl(postsUrl).build();
    }
    
    public User getUserById(Long Id) {
        return this.restClient.get()
                .uri("/users/{id}", Id)
                .retrieve()
                .body(User.class);
    }

    private User[] getAllUsers() {
        return this.restClient.get()
                .uri("/users")
                .retrieve()
                .body(User[].class);
    }

    private Post[] getAllPostsByUserId(int userId) {
        return this.restClient.get()
                .uri("/posts?userId={id}", userId)
                .retrieve()
                .body(Post[].class);
    }

    @Cacheable("getPostsWithCommentCountByUserId")
    public List<PostWithCommentCount> getPostsWithCommentCountByUserId(int userId) {
        System.out.println("---------------------------------------------------------");
        System.out.println("Service method called: getPostsWithCommentCountByUserId");
        System.out.println("---------------------------------------------------------");

        //fetch all posts for a specific user
        Post[] posts = this.restClient.get()
                .uri("/posts?userId={id}", userId)
                .retrieve()
                .body(Post[].class);

        List<PostWithCommentCount> postsWithPostCount = new ArrayList<>();

        for (Post post : posts) {
            // fetch comments for each post
            Comment[] comments = this.getCommentsByPostId(post.getId());
            // create temp vars
            PostWithCommentCount pwcc = new PostWithCommentCount();
            int commentCount = comments != null ? comments.length : 0;
            // convert post to post with comment object
            pwcc = this.convertPostToPostWithCommentCount(post, commentCount);
            // add post with comment object to array
            postsWithPostCount.add(pwcc);
        }
        
        return postsWithPostCount;
    }

    private UserWithPostCount convertUserToUserWithPostCount(User user, int postCount) {
        UserWithPostCount uwpc = new UserWithPostCount();
        uwpc.setId(user.getId());
        uwpc.setName(user.getName());
        uwpc.setUsername(user.getUsername());
        uwpc.setEmail(user.getEmail());
        uwpc.setPostCount(postCount);
        return uwpc;
    }

    private PostWithCommentCount convertPostToPostWithCommentCount(Post post, int commentCount) {
        PostWithCommentCount pwcc = new PostWithCommentCount();
        pwcc.setId(post.getId());
        pwcc.setUserId(post.getUserId());
        pwcc.setTitle(post.getTitle());
        pwcc.setBody(post.getBody());
        pwcc.setCommentCount(commentCount);
        return pwcc;
    }

    @Cacheable("getUsersWithPostCount")
    public List<UserWithPostCount> getUsersWithPostCount(){
        System.out.println("---------------------------------------------------------");
        System.out.println("Service method called: getUsersWithPostCount");
        System.out.println("---------------------------------------------------------");
        // fetch all users
        User[] users = this.getAllUsers();
        
        List<UserWithPostCount> usersWithPostCount = new ArrayList<>();

        for (User user : users) {
            // fetch posts for each user
            Post[] posts = this.getAllPostsByUserId(user.getId());
            UserWithPostCount uwpc = new UserWithPostCount();
            int postCount = posts != null ? posts.length : 0;
            uwpc = this.convertUserToUserWithPostCount(user, postCount);
            usersWithPostCount.add(uwpc);
        }
        
        return usersWithPostCount;
    }

    public Comment[] getCommentsByPostId(int postId){
        return this.restClient.get()
                .uri("comments?postId={id}", postId)
                .retrieve()
                .body(Comment[].class);
    }
}
