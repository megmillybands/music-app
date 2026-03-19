package com.example.music_app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SongDTO {
    private Long id;
    private String videoId;
    private String title;
    private String artist;
    private String thumbnail;

    public SongDTO(String videoId, String title, String artist) {
        this.videoId = videoId;
        this.title = title;
        this.artist = artist;
    }

    public SongDTO(String videoId, String title, String channel, String thumbnail) {
        this.videoId = videoId;
        this.title = title;
        this.artist = channel;
        this.thumbnail = thumbnail;
    }

    public SongDTO(Long songId, String title, String artist, String videoId) {
        this.id = songId;
        this.title = title;
        this.artist = artist;
        this.videoId = videoId;
    }
}
