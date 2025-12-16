package com.manjeetproject.socialmediaplatform.Post;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {


    private final PostService postService;


    public PostController(PostService postService) {
        this.postService = postService;
    }


    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postService.createPost(post);
    }


    @GetMapping("/user/{userId}")
    public List<Post> getPosts(@PathVariable String userId) {
        return postService.getPostsByUser(userId);
    }
}
