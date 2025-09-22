package com.example.demo.controller;

import com.example.demo.dto.CreateAlbumRequest;
import com.example.demo.model.Album;
import com.example.demo.model.ArtistProfile;
import com.example.demo.repository.AlbumRepository;
import com.example.demo.repository.ArtistProfileRepository;
import com.example.demo.service.AlbumService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/albums")
public class AlbumController {

    private final AlbumService albumService;
    
    @Autowired
    private AlbumRepository albumRepository;
    
    @Autowired
    private ArtistProfileRepository ArtistProfileRepository;
    

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @PostMapping("/create")
    public String createAlbum(@RequestBody CreateAlbumRequest request) {
        try {
            // Find the artist by ID
            ArtistProfile artist = ArtistProfileRepository.findById(request.getArtistId())
                    .orElseThrow(() -> new RuntimeException("Artist not found with ID: " + request.getArtistId()));

            // Create album
            Album album = new Album();
            album.setTitle(request.getTitle());
            album.setArtist(artist);
            album.setReleaseDate(request.getReleaseDate());

            Album savedAlbum = albumRepository.save(album);
            return "Successfully created";

        } catch (Exception e) {
            return "Registration failed";
        }
    }

    @GetMapping("/{id}")
    public Album get(@PathVariable Long id) {
        return albumService.getById(id).orElse(null);
    }

    @GetMapping("/artist/{artistId}")
    public List<Album> getByArtist(@PathVariable Long artistId) {
        return albumService.getByArtist(artistId);
    }

    @GetMapping
    public List<Album> getAll() {
        return albumService.getAll();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        albumService.delete(id);
        return "Album deleted successfully!";
    }
}
