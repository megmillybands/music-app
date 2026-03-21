function SongCard({ song, onAdd }) {
    return (
        <div>
            <img src={song.thumbnail} alt="" />
            <p>{song.title}</p>
            <p>{song.artist}</p>

            <button onClick={() => onAdd(song)}>
                Add to Playlist
            </button>
        </div>
    );
}

export default SongCard;