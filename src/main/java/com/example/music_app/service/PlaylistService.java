package com.example.music_app.service;

import com.example.music_app.dto.PlaylistDTO;
import com.example.music_app.dto.SongDTO;
import com.example.music_app.model.Playlist;
import com.example.music_app.model.Song;
import com.example.music_app.model.User;
import com.example.music_app.repository.PlaylistRepository;
import com.example.music_app.repository.SongRepository;
import com.example.music_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlaylistService {

    private final SongService songService;
    private final PlaylistRepository playlistRepository;
    private final SongRepository songRepository;
    private final UserRepository userRepository;

    public PlaylistDTO convertToPlaylistDTO(Playlist playlist) {
        List<Song> songs = playlist.getSongs();
        List<SongDTO> songDTOs = new ArrayList<>();
        if (songs == null) {
            return new PlaylistDTO(
                    playlist.getId(),
                    playlist.getName(),
                    songDTOs
            );
        } else {
            for (Song song : songs) {
                SongDTO songDTO = songService.convertToSongDTO(song);
                songDTOs.add(songDTO);
            }
        }
        return new PlaylistDTO(
                playlist.getId(),
                playlist.getName(),
                songDTOs
        );
    }

    public PlaylistDTO createPlaylist(String username, String name) {
        User user = userRepository.findByUsername(username).orElse(null);
        Playlist playlist = new Playlist();
        playlist.setName(name);
        playlist.setUser(user);

        playlistRepository.save(playlist);
        return convertToPlaylistDTO(playlist);
    }

    public List<PlaylistDTO> getUserPlaylists(User user) {
        List<Playlist> playlists = playlistRepository.findByUserId(user.getId());
        List<PlaylistDTO> playlistsDTO = new ArrayList<>();

        for (Playlist playlist : playlists) {
            PlaylistDTO item = convertToPlaylistDTO(playlist);
            playlistsDTO.add(item);
        }
        return playlistsDTO;
    }

    public PlaylistDTO getPlaylistByName(String playlistName) {
        Playlist playlist = playlistRepository.findByName(playlistName);
        return convertToPlaylistDTO(playlist);
    }

    public PlaylistDTO renamePlaylist(User user, Long playlistId, String playlistName) {
        Playlist playlist = playlistRepository.findById(playlistId).orElse(null);
        if (playlist != null) {
            if (playlist.getUser() == user) {
                playlist.setName(playlistName);
            } else {
                return null;
            }
        } else {
            return null;
//            THIS MIGHT NEED FIXING ^^
        }
        playlistRepository.save(playlist);
        return convertToPlaylistDTO(playlist);
    }

    public void deletePlaylist(User user, Long playlistId) {
        Playlist playlist = playlistRepository.findById(playlistId).orElse(null);
        if (playlist != null) {
            playlistRepository.delete(playlist);
        }
    }

    public PlaylistDTO addSong(User user, Long playlistId, Song song) {
        Playlist playlist = playlistRepository.findById(playlistId).orElseThrow();
        playlist.getSongs().add(song);

        playlistRepository.save(playlist);
        return convertToPlaylistDTO(playlist);
    }

    public PlaylistDTO removeSong(User user, Long playlistId, String youtubeVideoId) {
        Playlist playlist = playlistRepository.findById(playlistId).orElseThrow();
        songRepository.findByVideoId(youtubeVideoId).ifPresent(existingSong -> playlist.getSongs().remove(existingSong));

        playlistRepository.save(playlist);
        return convertToPlaylistDTO(playlist);
    }
}
