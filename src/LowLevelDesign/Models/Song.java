package LowLevelDesign.Models;

public class Song {
    private String songId;
    private String title;
    private int duration;
    private Artist artist;

    public Song(String songId, String title, int duration, Artist artist) {
        this.songId = songId;
        this.title = title;
        this.duration = duration;
        this.artist = artist;
    }

    @Override
    public String toString() {
        return "Song{" +
                "songId='" + songId + '\'' +
                ", title='" + title + '\'' +
                ", duration=" + duration +
                ", artist=" + artist +
                '}';
    }

    public void setSongId(String songId) {
        this.songId = songId;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSongId() {
        return songId;
    }

    public Artist getArtist() {
        return artist;
    }

    public int getDuration() {
        return duration;
    }

    public String getTitle() {
        return title;
    }
}
