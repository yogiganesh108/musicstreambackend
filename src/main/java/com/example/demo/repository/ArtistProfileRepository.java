package com.example.demo.repository;

import com.example.demo.model.ArtistProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ArtistProfileRepository extends JpaRepository<ArtistProfile, Long> {
    Optional<ArtistProfile> findByStageName(String stageName);
    Optional<ArtistProfile> findByUserId(Long userId);
    
    
}
