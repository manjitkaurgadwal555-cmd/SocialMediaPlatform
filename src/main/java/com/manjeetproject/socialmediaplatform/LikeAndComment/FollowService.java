package com.manjeetproject.socialmediaplatform.LikeAndComment;

import com.manjeetproject.socialmediaplatform.User.User;
import com.manjeetproject.socialmediaplatform.User.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class FollowService {
    private final UserRepository userRepository;


    public FollowService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public void followUser(String userId, String targetId) {
        User user = userRepository.findById(userId).orElseThrow();
        User target = userRepository.findById(targetId).orElseThrow();


        user.getFollowing().add(targetId);
        target.getFollowers().add(userId);


        userRepository.save(user);
        userRepository.save(target);
    }


    public void unfollowUser(String userId, String targetId) {
        User user = userRepository.findById(userId).orElseThrow();
        User target = userRepository.findById(targetId).orElseThrow();


        user.getFollowing().remove(targetId);
        target.getFollowers().remove(userId);


        userRepository.save(user);
        userRepository.save(target);
    }
}
