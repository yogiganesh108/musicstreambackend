package com.example.demo.dto;

public class CreateTrackRequest {
    private String title;
    private Integer duration;
    private Long albumId;
    private Long artistId;
    private String fileUrl;

    // Constructors
    public CreateTrackRequest() {}

    public CreateTrackRequest(String title, Integer duration, Long albumId, Long artistId, String fileUrl) {
        this.title = title;
        this.duration = duration;
        this.albumId = albumId;
        this.artistId = artistId;
        this.fileUrl = fileUrl;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public Long getAlbumId() { return albumId; }
    public void setAlbumId(Long albumId) { this.albumId = albumId; }

    public Long getArtistId() { return artistId; }
    public void setArtistId(Long artistId) { this.artistId = artistId; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
}
