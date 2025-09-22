package com.example.demo.service;

import com.example.demo.model.ArtistProfile;
import com.example.demo.repository.ArtistProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistProfileService {

    private final ArtistProfileRepository artistProfileRepository;

    public ArtistProfileService(ArtistProfileRepository artistProfileRepository) {
        this.artistProfileRepository = artistProfileRepository;
    }

    public ArtistProfile createArtistProfile(ArtistProfile artistProfile) {
        return artistProfileRepository.save(artistProfile);
    }

    public Optional<ArtistProfile> getById(Long id) {
        return artistProfileRepository.findById(id);
    }

    public Optional<ArtistProfile> getByUserId(Long userId) {
        return artistProfileRepository.findByUserId(userId);
    }

    public List<ArtistProfile> getAll() {
        return artistProfileRepository.findAll();
    }

    public void delete(Long id) {
        artistProfileRepository.deleteById(id);
    }
}
