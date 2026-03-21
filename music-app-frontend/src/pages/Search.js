import { useState } from "react";
import { searchSongs } from "../services/songService";
import SearchBar from "../components/SearchBar";
import SongCard from "../components/SongCard";

function Search() {
    const [query, setQuery] = useState("");
    const [results, setResults] = useState([]);

    const handleSearch = async () => {
        const res = await searchSongs(query);
        setResults(res.data);
    };

    return (
        <div>
            <h1>Music Search</h1>

            <SearchBar
                query={query}
                setQuery={setQuery}
                onSearch={handleSearch}
            />

            {results.map((song) => (
                <SongCard key={song.videoId} song={song} />
            ))}
        </div>
    );
}

export default Search;