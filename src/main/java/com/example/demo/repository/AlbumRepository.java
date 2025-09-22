package com.example.demo.repository;

import com.example.demo.model.Album;
import com.example.demo.model.ArtistProfile;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlbumRepository extends JpaRepository<Album, Long> {
    List<Album> findByArtistId(Long artistId);
    List<Album> findByArtist(ArtistProfile artist);
}
