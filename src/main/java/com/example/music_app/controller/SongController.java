package com.example.music_app.controller;

import com.example.music_app.dto.PlaylistDTO;
import com.example.music_app.dto.SongDTO;
import com.example.music_app.model.Song;
import com.example.music_app.model.User;
import com.example.music_app.repository.SongRepository;
import com.example.music_app.repository.UserRepository;
import com.example.music_app.security.CustomUserDetails;
import com.example.music_app.service.CustomUserDetailsService;
import com.example.music_app.service.PlaylistService;
import com.example.music_app.service.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/youtube")
@RequiredArgsConstructor
public class SongController {

    private final SongService songService;
    private final SongRepository songRepository;
    private final PlaylistService playlistService;
    private final UserRepository userRepository;
    private final CustomUserDetailsService customUserDetailsService;

    @GetMapping("/search")
    public List<SongDTO> searchVideos(@RequestBody String q) {
        return songService.searchVideos(q);
    }

    @PostMapping("/{videoId}/add-song")
    public PlaylistDTO addSongToPlaylist(@RequestParam Long playlistId, @PathVariable Long videoId, @RequestBody SongDTO songDTO) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getPrincipal() == null) {
            throw new RuntimeException("User not authenticated");
        }
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = customUserDetailsService.loadUserByUsername(userDetails.getUsername()).user();
        Song song = songService.getOrCreateSong(songDTO);

        return playlistService.addSong(user, playlistId, song);
    }

}