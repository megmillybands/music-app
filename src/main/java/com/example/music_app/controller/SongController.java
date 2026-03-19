package com.example.music_app.controller;

import com.example.music_app.dto.SongDTO;
import com.example.music_app.model.Song;
import com.example.music_app.repository.SongRepository;
import com.example.music_app.service.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/youtube")
@RequiredArgsConstructor
public class SongController {

    private final SongService songService;
    private final SongRepository songRepository;

    @GetMapping("/search")
    public List<SongDTO> searchVideos(@RequestParam String q) {
        return songService.searchVideos(q);
    }

    @GetMapping("/{videoId}")
    public SongDTO getSong(@PathVariable String videoId) {
        Optional<Song> song = songRepository.findByVideoId(videoId);
        return song.map(songService::convertToSongDTO).orElse(null);
    }

    @PutMapping("/{videoId}/update")
    public SongDTO updateSong(@PathVariable String videoId, @RequestBody SongDTO songDTO) {
        return songService.updateSong(videoId, songDTO);
    }
}