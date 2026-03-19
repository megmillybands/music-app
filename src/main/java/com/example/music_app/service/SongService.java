package com.example.music_app.service;

import com.example.music_app.dto.SongDTO;
import com.example.music_app.model.Song;
import com.example.music_app.repository.PlaylistRepository;
import com.example.music_app.repository.SongRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SongService {

    @Value("${youtube.api.key}")
    private String apiKey;
    private final SongRepository songRepository;
    PlaylistService playlistService;
    PlaylistRepository playlistRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public SongDTO convertToSongDTO(Song song) {
        return new SongDTO(
                song.getSongId(),
                song.getTitle(),
                song.getArtist(),
                song.getYoutubeVideoId()
        );
    }

    public List<SongDTO> searchVideos(String query) {

        String url = UriComponentsBuilder
                .fromUriString("https://www.googleapis.com/youtube/v3/search")
                .queryParam("part", "snippet")
                .queryParam("maxResults", 10)
                .queryParam("q", query)
                .queryParam("type", "video")
                .queryParam("key", apiKey)
                .toUriString();

        String response = restTemplate.getForObject(url, String.class);

        List<SongDTO> videos = new ArrayList<>();

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response);
            JsonNode items = root.get("items");

            for (JsonNode item : items) {
                String videoId = item
                        .get("id")
                        .get("videoId")
                        .asText();

                String title = item
                        .get("snippet")
                        .get("title")
                        .asText();

                String channel = item
                        .get("snippet")
                        .get("channelTitle")
                        .asText();

                String thumbnail = item
                        .get("snippet")
                        .get("thumbnails")
                        .get("default")
                        .get("url")
                        .asText();
                
                videos.add(new SongDTO(videoId, title, channel, thumbnail));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return videos;
    }


    public Song convertToSong(SongDTO songDTO) {
        Song song = new Song();

        song.setTitle(songDTO.getTitle());
        song.setArtist(songDTO.getArtist());
        song.setYoutubeVideoId(songDTO.getVideoId());
        song.setUrl("https://www.youtube.com/watch?v=" + songDTO.getVideoId());

        return song;
    }


    public Song getOrCreateSong(SongDTO songDTO) {
        Optional<Song> existing = songRepository.findByYoutubeVideoId(songDTO.getVideoId());
        if (existing.isPresent()) {
            return existing.get();
        }
        Song song = convertToSong(songDTO);

        return songRepository.save(song);
    }


    public Song getOrCreateFromVideoId(String videoId) {
        Optional<Song> existing = songRepository.findByYoutubeVideoId(videoId);
        if (existing.isPresent()) {
            return existing.get();
        }
        Song song = new Song();
        song.setYoutubeVideoId(videoId);
        return songRepository.save(song);
    }
}