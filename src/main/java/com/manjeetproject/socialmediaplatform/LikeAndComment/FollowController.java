package com.manjeetproject.socialmediaplatform.LikeAndComment;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/follow")
public class FollowController {
    private final FollowService followService;


    public FollowController(FollowService followService) {
        this.followService = followService;
    }


    @PostMapping("/{userId}/{targetId}")
    public void follow(@PathVariable String userId, @PathVariable String targetId) {
        followService.followUser(userId, targetId);
    }


    @DeleteMapping("/{userId}/{targetId}")
    public void unfollow(@PathVariable String userId, @PathVariable String targetId) {
        followService.unfollowUser(userId, targetId);
    }
}
