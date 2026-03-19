package com.example.music_app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class YouTubeVideoDTO {
    private String videoId;
    private String title;
    private String channelName;
}
