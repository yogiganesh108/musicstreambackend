package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "followers")
public class Follow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "follower_id", nullable = false)
    private User follower;

    @ManyToOne
    @JoinColumn(name = "following_artist_id", nullable = false)
    private User followingArtist;

    @Column(name = "followed_at")
    private LocalDateTime followedAt;

    public Follow() {}

    public Follow(User follower, User followingArtist) {
        this.follower = follower;
        this.followingArtist = followingArtist;
        this.followedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getFollower() { return follower; }
    public void setFollower(User follower) { this.follower = follower; }

    public User getFollowingArtist() { return followingArtist; }
    public void setFollowingArtist(User followingArtist) { this.followingArtist = followingArtist; }

    public LocalDateTime getFollowedAt() { return followedAt; }
    public void setFollowedAt(LocalDateTime followedAt) { this.followedAt = followedAt; }
}
