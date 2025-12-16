package com.manjeetproject.socialmediaplatform.LikeAndComment;

import com.manjeetproject.socialmediaplatform.Post.Post;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/likes")
public class LikeController {
    private final LikeService likeService;


    public LikeController(LikeService likeService) {
        this.likeService = likeService;
    }


    @PostMapping("/{postId}/{userId}")
    public Post likePost(@PathVariable String postId, @PathVariable String userId) {
        return likeService.likePost(postId, userId);
    }


    @DeleteMapping("/{postId}/{userId}")
    public Post unlikePost(@PathVariable String postId, @PathVariable String userId) {
        return likeService.unlikePost(postId, userId);
    }
}
