package com.example.demo.controller;

import com.example.demo.dto.CreateTrackRequest;
import com.example.demo.model.Album;
import com.example.demo.model.ArtistProfile;
import com.example.demo.model.Track;
import com.example.demo.repository.AlbumRepository;
import com.example.demo.repository.ArtistProfileRepository;
import com.example.demo.repository.TrackRepository;
import com.example.demo.service.AlbumService;
import com.example.demo.service.ArtistProfileService;
import com.example.demo.service.AzureBlobService;
import com.example.demo.service.TrackService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/tracks")
public class TrackController {

    private final TrackService trackService;
    private final AzureBlobService azureBlobService;
    private final AlbumService albumService;
    private final ArtistProfileService artistProfileService;
    
    @Autowired
    AlbumRepository albumRepository;
    @Autowired
    ArtistProfileRepository artistRepository;
    @Autowired
    TrackRepository trackRepository;

    public TrackController(
            TrackService trackService,
            AzureBlobService azureBlobService,
            AlbumService albumService,
            ArtistProfileService artistProfileService
    ) {
        this.trackService = trackService;
        this.azureBlobService = azureBlobService;
        this.albumService = albumService;
        this.artistProfileService = artistProfileService;
    }

    // Upload track with file + album + artist
    @PostMapping("/upload")
    public String createTrack(@RequestBody CreateTrackRequest request) {
        try {
            Album album = albumRepository.findById(request.getAlbumId())
                    .orElseThrow(() -> new RuntimeException("Album not found"));
            
            ArtistProfile artist = artistRepository.findById(request.getArtistId())
                    .orElseThrow(() -> new RuntimeException("Artist not found"));

            Track track = new Track();
            track.setTitle(request.getTitle());
            track.setDuration(request.getDuration());
            track.setAlbum(album);
            track.setArtist(artist);
            track.setFileUrl(request.getFileUrl());

            trackRepository.save(track);
            return "Track created successfully";

        } catch (Exception e) {
            return "Track creation failed: " + e.getMessage();
        }
    }

    @GetMapping("/{id}")
    public Track get(@PathVariable Long id) {
        return trackService.getById(id).orElse(null);
    }

    @GetMapping("/album/{albumId}")
    public List<Track> getByAlbum(@PathVariable Long albumId) {
        return trackService.getByAlbum(albumId);
    }

    @GetMapping("/artist/{artistId}")
    public List<Track> getByArtist(@PathVariable Long artistId) {
        return trackService.getByArtist(artistId);
    }

    @GetMapping
    public List<Track> getAll() {
        return trackService.getAll();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        trackService.delete(id);
        return "Track deleted successfully!";
    }
}
