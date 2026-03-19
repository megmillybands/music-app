package com.example.music_app.controller;

import com.example.music_app.dto.PlaylistCreateRequest;
import com.example.music_app.dto.PlaylistDTO;
import com.example.music_app.dto.SongDTO;
import com.example.music_app.model.Song;
import com.example.music_app.model.User;
import com.example.music_app.security.CustomUserDetails;
import com.example.music_app.service.CustomUserDetailsService;
import com.example.music_app.service.PlaylistService;
import com.example.music_app.service.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists")
@RequiredArgsConstructor
public class PlaylistController {

    private final PlaylistService playlistService;
    private final CustomUserDetailsService customUserDetailsService;
    private final SongService songService;

    @GetMapping("/my-playlists")
    public List<PlaylistDTO> getUserPlaylists(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return (playlistService.getUserPlaylists(userDetails.user()));
    }

    @PostMapping("/create")
    public PlaylistDTO createPlaylist(@AuthenticationPrincipal CustomUserDetails userDetails, @RequestBody PlaylistCreateRequest request) {
        return playlistService.createPlaylist(
                userDetails.getUsername(),
                request.getName()
        );
    }

    @GetMapping("/{playlistName}")
    public PlaylistDTO getPlaylistByName(@PathVariable String playlistName) {
        return playlistService.getPlaylistByName(playlistName);
    }

    @PutMapping("/{playlistId}/rename")
    public PlaylistDTO renamePlaylist(@AuthenticationPrincipal CustomUserDetails userDetails, @PathVariable Long playlistId, @RequestBody PlaylistCreateRequest playlistName) {
        User user = customUserDetailsService.loadUserByUsername(userDetails.getUsername()).user();
        return playlistService.renamePlaylist(user, playlistId, playlistName.getName());
    }

    @DeleteMapping("/{playlistId}/delete")
    public void deletePlaylist(@AuthenticationPrincipal CustomUserDetails userDetails, @PathVariable Long playlistId) {
        User user = customUserDetailsService.loadUserByUsername(userDetails.getUsername()).user();
        playlistService.deletePlaylist(user, playlistId);
    }

    @PostMapping("/{playlistId}/add-song")
    public PlaylistDTO addSong(@AuthenticationPrincipal CustomUserDetails userDetails, @PathVariable Long playlistId, @RequestBody SongDTO songDTO) {
        User user = customUserDetailsService.loadUserByUsername(userDetails.getUsername()).user();
        Song song = songService.getOrCreateSong(songDTO);
        return playlistService.addSong(user, playlistId, song);
    }

    @DeleteMapping("/{playlistId}/remove-song/{youtubeVideoId}")
    public PlaylistDTO removeSong(@AuthenticationPrincipal CustomUserDetails userDetails, @PathVariable Long playlistId, @PathVariable String youtubeVideoId) {
        User user = customUserDetailsService.loadUserByUsername(userDetails.getUsername()).user();

        return playlistService.removeSong(user, playlistId, youtubeVideoId);
    }
}
