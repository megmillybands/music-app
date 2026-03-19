package com.example.music_app.service;

import com.example.music_app.dto.SongDTO;
import com.example.music_app.model.Song;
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
    private final RestTemplate restTemplate = new RestTemplate();


    public List<SongDTO> searchVideos(String query) {
        String url = UriComponentsBuilder
                .fromUriString("https://www.googleapis.com/youtube/v3/search")
                .queryParam("part", "snippet")
                .queryParam("q", query)
                .queryParam("order", "relevance")
                .queryParam("maxResults", 10)
                .queryParam("key", apiKey)
                .toUriString();

        String response = restTemplate.getForObject(url, String.class);

        List<SongDTO> videos = new ArrayList<>();

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response);

            JsonNode items = root.get("items");

            if (root.has("error")) {
                System.out.println("YOUTUBE API ERROR: " + root.get("error").toPrettyString());
                return videos;
            }
            if (items == null || !items.isArray()) {
                System.out.println("No items found in response");
                return videos;
            }
            for (JsonNode item : items) {

                JsonNode idNode = item.get("id");

                if (idNode == null || idNode.get("videoId") == null) {
                    continue;
                }
                String videoId = idNode.get("videoId").asText();

                JsonNode snippet = item.get("snippet");

                if (snippet == null) continue;

                String title = snippet.get("title").asText();
                String artist = snippet.get("channelTitle").asText();

                String thumbnail = snippet
                        .get("thumbnails")
                        .get("medium")
                        .get("url")
                        .asText();

                SongDTO dto = new SongDTO();
                dto.setVideoId(videoId);
                dto.setTitle(title);
                dto.setArtist(artist);
                dto.setThumbnail(thumbnail);
                videos.add(dto);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return videos;
    }


    public SongDTO convertToSongDTO(Song song) {
        return new SongDTO(
                song.getVideoId(),
                song.getTitle(),
                song.getArtist(),
                song.getThumbnail()
        );
    }


    public Song convertToSong(SongDTO songDTO) {
        Song song = new Song();

        song.setVideoId(songDTO.getVideoId());
        song.setTitle(songDTO.getTitle());
        song.setArtist(songDTO.getArtist());
        song.setThumbnail(songDTO.getThumbnail());

        return song;
    }


    public Song getOrCreateSong(SongDTO songDTO) {
        Optional<Song> existing = songRepository.findByVideoId(songDTO.getVideoId());
        if (existing.isPresent()) {
            return existing.get();
        }
        Song song = convertToSong(songDTO);

        return songRepository.save(song);
    }


    public Song getOrCreateFromVideoId(String videoId) {
        Optional<Song> existing = songRepository.findByVideoId(videoId);
        if (existing.isPresent()) {
            return existing.get();
        }
        Song song = new Song();
        song.setVideoId(videoId);
        return songRepository.save(song);
    }


    public SongDTO updateSong(String videoId, SongDTO dto) {
        Song song = songRepository.findByVideoId(videoId)
                .orElseThrow(() -> new RuntimeException("Song not found"));
        song.setTitle(dto.getTitle());
        song.setArtist(dto.getArtist());

        songRepository.save(song);
        return convertToSongDTO(song);
    }
}