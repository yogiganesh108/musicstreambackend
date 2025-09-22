package com.example.demo.service;

import com.example.demo.model.Track;
import com.example.demo.repository.TrackRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrackService {

    private final TrackRepository trackRepository;

    public TrackService(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }

    public Track createTrack(Track track) {
        return trackRepository.save(track);
    }

    public Optional<Track> getById(Long id) {
        return trackRepository.findById(id);
    }

    public List<Track> getByAlbum(Long albumId) {
        return trackRepository.findByAlbumId(albumId);
    }

    public List<Track> getByArtist(Long artistId) {
        return trackRepository.findByArtistId(artistId);
    }

    public List<Track> getAll() {
        return trackRepository.findAll();
    }

    public void delete(Long id) {
        trackRepository.deleteById(id);
    }
}
