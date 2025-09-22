package com.example.demo.controller;

import com.example.demo.model.Follow;
import com.example.demo.model.User;
import com.example.demo.repository.FollowRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/follows")
public class FollowController {

    private final FollowRepository followRepository;
    private final UserRepository userRepository;

    public FollowController(FollowRepository followRepository, UserRepository userRepository) {
        this.followRepository = followRepository;
        this.userRepository = userRepository;
    }

    // Follow an artist
    @PostMapping("/follow")
    public ResponseEntity<?> followArtist(@RequestParam Long followerId, @RequestParam Long artistId) {
        if (followerId.equals(artistId)) {
            return ResponseEntity.badRequest().body("User cannot follow themselves");
        }

        if (followRepository.existsByFollowerIdAndFollowingArtistId(followerId, artistId)) {
            return ResponseEntity.badRequest().body("Already following this artist");
        }

        User follower = userRepository.findById(followerId)
                .orElseThrow(() -> new RuntimeException("Follower not found"));
        User artist = userRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        Follow follow = new Follow(follower, artist);
        Follow savedFollow = followRepository.save(follow);

        return ResponseEntity.ok(savedFollow);
    }

    // Unfollow an artist
    @DeleteMapping("/unfollow")
    public ResponseEntity<?> unfollowArtist(@RequestParam Long followerId, @RequestParam Long artistId) {
        Optional<Follow> follow = followRepository.findByFollowerIdAndFollowingArtistId(followerId, artistId);
        
        if (follow.isEmpty()) {
            return ResponseEntity.badRequest().body("Not following this artist");
        }

        followRepository.delete(follow.get());
        return ResponseEntity.ok("Unfollowed successfully");
    }

    // Get all followers of an artist
    @GetMapping("/artist/{artistId}/followers")
    public List<Follow> getArtistFollowers(@PathVariable Long artistId) {
        return followRepository.findByFollowingArtistId(artistId);
    }

    // Get all artists followed by a user
    @GetMapping("/user/{userId}/following")
    public List<Follow> getUserFollowing(@PathVariable Long userId) {
        return followRepository.findByFollowerId(userId);
    }

    // Get follower count for an artist
    @GetMapping("/artist/{artistId}/count")
    public ResponseEntity<Long> getFollowerCount(@PathVariable Long artistId) {
        Long count = followRepository.countFollowersByArtistId(artistId);
        return ResponseEntity.ok(count);
    }

    // Check if user follows artist
    @GetMapping("/check")
    public ResponseEntity<Boolean> checkIfFollowing(@RequestParam Long followerId, @RequestParam Long artistId) {
        boolean isFollowing = followRepository.existsByFollowerIdAndFollowingArtistId(followerId, artistId);
        return ResponseEntity.ok(isFollowing);
    }

    // Get all follows (for admin)
    @GetMapping
    public List<Follow> getAllFollows() {
        return followRepository.findAll();
    }
}
