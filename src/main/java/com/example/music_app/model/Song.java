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
    private String videoId;
    private String title;
    private String artist;
    private String thumbnail;
}
