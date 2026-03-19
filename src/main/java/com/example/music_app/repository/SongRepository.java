package com.example.music_app.repository;

import com.example.music_app.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {
    Optional<Song> findByYoutubeVideoId(String youtubeVideoId);
    Optional<Song> findBySongId(Long id);
}
