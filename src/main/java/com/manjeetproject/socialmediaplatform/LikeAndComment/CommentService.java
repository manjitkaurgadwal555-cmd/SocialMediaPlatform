package com.manjeetproject.socialmediaplatform.LikeAndComment;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentService {
    private final CommentRepository commentRepository;


    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }


    public Comment addComment(Comment comment) {
        comment.setCreatedAt(LocalDateTime.now());
        return commentRepository.save(comment);
    }


    public List<Comment> getCommentsByPost(String postId) {
        return commentRepository.findByPostId(postId);
    }
}
