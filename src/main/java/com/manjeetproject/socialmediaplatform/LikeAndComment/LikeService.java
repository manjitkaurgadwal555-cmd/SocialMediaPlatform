package com.manjeetproject.socialmediaplatform.LikeAndComment;

import com.manjeetproject.socialmediaplatform.Post.Post;
import com.manjeetproject.socialmediaplatform.Post.PostRepository;
import org.springframework.stereotype.Service;

@Service
public class LikeService {
    private final PostRepository postRepository;


    public LikeService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }


    public Post likePost(String postId, String userId) {
        Post post = postRepository.findById(postId).orElseThrow();
        post.getLikedBy().add(userId);
        return postRepository.save(post);
    }


    public Post unlikePost(String postId, String userId) {
        Post post = postRepository.findById(postId).orElseThrow();
        post.getLikedBy().remove(userId);
        return postRepository.save(post);
    }
}