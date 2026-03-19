package com.example.music_app.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "songs")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long songId;
    private String title;
    private String artist;
    private String youtubeVideoId;
    private String url;

    public Song(String title, String artist, String youtubeVideoId, String url) {
        this.title = title;
        this.artist = artist;
        this.youtubeVideoId = youtubeVideoId;
        this.url = url;
    }
}
