package com.example.music_app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PlaylistDTO {
    private Long id;
    private String name;
    private List<SongDTO> songs;

    public PlaylistDTO(String name, List<SongDTO> songs) {
        this.name = name;
        this.songs = songs;
    }
}
