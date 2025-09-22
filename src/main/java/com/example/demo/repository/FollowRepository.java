package com.example.demo.repository;

import com.example.demo.model.Follow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface FollowRepository extends JpaRepository<Follow, Long> {
    
    List<Follow> findByFollowerId(Long followerId);
    
    List<Follow> findByFollowingArtistId(Long artistId);
    
    Optional<Follow> findByFollowerIdAndFollowingArtistId(Long followerId, Long artistId);
    
    boolean existsByFollowerIdAndFollowingArtistId(Long followerId, Long artistId);
    
    @Query("SELECT COUNT(f) FROM Follow f WHERE f.followingArtist.id = :artistId")
    Long countFollowersByArtistId(@Param("artistId") Long artistId);
}
