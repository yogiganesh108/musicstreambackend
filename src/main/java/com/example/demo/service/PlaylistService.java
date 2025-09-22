package com.example.demo.service;

import com.example.demo.model.Playlist;
import com.example.demo.model.Track;
import com.example.demo.repository.PlaylistRepository;
import com.example.demo.repository.TrackRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final TrackRepository trackRepository;

    public PlaylistService(PlaylistRepository playlistRepository, TrackRepository trackRepository) {
        this.playlistRepository = playlistRepository;
        this.trackRepository = trackRepository;
    }

    public Playlist createPlaylist(Playlist playlist) {
        return playlistRepository.save(playlist);
    }

    public Optional<Playlist> getById(Long id) {
        return playlistRepository.findById(id);
    }

    public List<Playlist> getByUser(Long userId) {
        return playlistRepository.findByUserId(userId);
    }

    public List<Playlist> getAll() {
        return playlistRepository.findAll();
    }

    public void delete(Long id) {
        playlistRepository.deleteById(id);
    }

    public Playlist addTrack(Long playlistId, Long trackId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));
        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found"));
        playlist.getTracks().add(track);
        return playlistRepository.save(playlist);
    }

    public Playlist removeTrack(Long playlistId, Long trackId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));
        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found"));
        playlist.getTracks().remove(track);
        return playlistRepository.save(playlist);
    }
}
