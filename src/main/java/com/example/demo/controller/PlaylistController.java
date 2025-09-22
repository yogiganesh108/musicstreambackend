package com.example.demo.controller;

import com.example.demo.dto.CreatePlaylistRequest;
import com.example.demo.model.Playlist;
import com.example.demo.model.Track;
import com.example.demo.model.User;
import com.example.demo.repository.PlaylistRepository;
import com.example.demo.repository.TrackRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.PlaylistService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    @Autowired
    private PlaylistRepository playlistRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TrackRepository trackRepository;

    @PostMapping("/create")
    public String createPlaylist(@RequestBody CreatePlaylistRequest request) {
        try {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with ID: " + request.getUserId()));

            Playlist playlist = new Playlist();
            playlist.setName(request.getName());
            playlist.setDescription(request.getDescription());
            playlist.setTitle(request.getTitle());
            playlist.setUser(user);

            Playlist savedPlaylist = playlistRepository.save(playlist);
            return "Successfully created";

        } catch (Exception e) {
            return "Registration failed";
        }
    }

    @PostMapping("/{playlistId}/tracks/{trackId}")
    public ResponseEntity<String> addTrackToPlaylist(@PathVariable Long playlistId, @PathVariable Long trackId) {
        try {
            Playlist playlist = playlistRepository.findById(playlistId)
                    .orElseThrow(() -> new RuntimeException("Playlist not found"));

            Track track = trackRepository.findById(trackId)
                    .orElseThrow(() -> new RuntimeException("Track not found"));

            playlist.getTracks().add(track);
            playlistRepository.save(playlist);

            return ResponseEntity.ok("Track added to playlist successfully");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error adding track to playlist");
        }
    }

    @DeleteMapping("/{playlistId}/tracks/{trackId}")
    public ResponseEntity<String> removeTrackFromPlaylist(@PathVariable Long playlistId, @PathVariable Long trackId) {
        try {
            Playlist playlist = playlistRepository.findById(playlistId)
                    .orElseThrow(() -> new RuntimeException("Playlist not found"));

            Track track = trackRepository.findById(trackId)
                    .orElseThrow(() -> new RuntimeException("Track not found"));

            playlist.getTracks().remove(track);
            playlistRepository.save(playlist);

            return ResponseEntity.ok("Track removed from playlist successfully");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error removing track from playlist");
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Playlist>> getPlaylistsByUser(@PathVariable Long userId) {
        List<Playlist> playlists = playlistRepository.findByUserId(userId);
        return ResponseEntity.ok(playlists);
    }

    @GetMapping("/{playlistId}")
    public ResponseEntity<Playlist> getPlaylistById(@PathVariable Long playlistId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));
        return ResponseEntity.ok(playlist);
    }
}
