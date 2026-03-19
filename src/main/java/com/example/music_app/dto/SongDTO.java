package com.example.music_app.dto;

import lombok.Data;

@Data
public class SongDTO {
    private String videoId;
    private String title;
    private String artist;
    private String thumbnail;

    public SongDTO(String videoId, String title, String artist, String thumbnail) {
        this.videoId = videoId;
        this.title = title;
        this.artist = artist;
        this.thumbnail = thumbnail;
    }

    public SongDTO() {
    }
}
