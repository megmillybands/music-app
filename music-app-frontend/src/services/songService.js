import API from "./api";

export const searchSongs = (query) =>
    API.get(`/youtube/search?q=${encodeURIComponent(query)}`);