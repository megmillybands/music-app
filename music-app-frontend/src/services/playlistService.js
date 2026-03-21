import API from "./api";

export const getPlaylists = () =>
    API.get("/playlists");

export const createPlaylist = (name) =>
    API.post("/playlists", { name });

export const addSongToPlaylist = (playlistId, song) =>
    API.post(`/playlists/${playlistId}/songs`, song);