package LowLevelDesign.Models;

public class Artist {
    private String artistId;
    private String name;
    private String genre;

    public Artist(String artistId, String genre, String name) {
        this.artistId = artistId;
        this.genre = genre;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Artist{" +
                "artistId='" + artistId + '\'' +
                ", name='" + name + '\'' +
                ", genre='" + genre + '\'' +
                '}';
    }

    public String getArtistId() {
        return artistId;
    }

    public String getGenre() {
        return genre;
    }

    public String getName() {
        return name;
    }
}
