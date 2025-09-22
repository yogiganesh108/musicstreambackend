package com.example.demo.controller;

import com.example.demo.dto.CreateArtistRequest;
import com.example.demo.model.ArtistProfile;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.ArtistProfileService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artists")
@CrossOrigin(origins = "*")
public class ArtistController {

    private final ArtistProfileService artistProfileService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private com.example.demo.repository.ArtistProfileRepository artistRepository;

    public ArtistController(ArtistProfileService artistProfileService) {
        this.artistProfileService = artistProfileService;
    }
    
    @PostMapping("/create")
    public String createArtist(@RequestBody CreateArtistRequest request) {
        try {
            // Find the user by ID
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with ID: " + request.getUserId()));

            // Check if artist profile already exists for this user
            if (artistRepository.findByUserId(request.getUserId()).isPresent()) {
                return "Already exists";
            }

            // Create artist profile
            ArtistProfile artist = new ArtistProfile();
            artist.setUser(user);
            artist.setStageName(request.getStageName());
            artist.setGenre(request.getGenre());
            artist.setBio(request.getBio());

            ArtistProfile savedArtist = artistRepository.save(artist);
            return "Successfully created";

        } catch (Exception e) {
        	return "Registration failed";
        }
    }
    
    

    

    @GetMapping("/{id}")
    public ArtistProfile get(@PathVariable Long id) {
        return artistProfileService.getById(id).orElse(null);
    }

    @GetMapping
    public List<ArtistProfile> getAll() {
        return artistProfileService.getAll();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        artistProfileService.delete(id);
        return "Artist deleted successfully!";
    }
}
