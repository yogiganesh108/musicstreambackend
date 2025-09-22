package com.example.demo.dto;

public class CreatePlaylistRequest {
    private String name;
    private String description;
    private Long userId;
    private String title;
    

    // Getters and Setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public String getTitle() {
		return title;
	}
    	public void setTitle(String title) {
		this.title = title;
	}
}
