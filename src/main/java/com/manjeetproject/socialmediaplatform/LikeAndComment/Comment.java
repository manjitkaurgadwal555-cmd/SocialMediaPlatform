package com.manjeetproject.socialmediaplatform.LikeAndComment;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    private String id;
    private String postId;
    private String userId;
    private String content;
    private LocalDateTime createdAt;




}
