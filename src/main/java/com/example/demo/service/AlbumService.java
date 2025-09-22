package com.example.demo.service;

import com.example.demo.model.Album;
import com.example.demo.repository.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlbumService {

    private final AlbumRepository albumRepository;

    public AlbumService(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }

    public Album createAlbum(Album album) {
        return albumRepository.save(album);
    }

    public Optional<Album> getById(Long id) {
        return albumRepository.findById(id);
    }

    public List<Album> getByArtist(Long artistId) {
        return albumRepository.findByArtistId(artistId);
    }

    public List<Album> getAll() {
        return albumRepository.findAll();
    }

    public void delete(Long id) {
        albumRepository.deleteById(id);
    }
}
