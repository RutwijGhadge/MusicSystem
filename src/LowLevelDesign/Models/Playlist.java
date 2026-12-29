package LowLevelDesign.Models;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String playlistId;
    private String name;
    private List<Song>songs;

    public Playlist(String playlistId, String name) {
        this.playlistId = playlistId;
        this.songs = new ArrayList<>();
        this.name = name;
    }

    //Avoid Adding Duplicate Song
    public void addSong(Song song){
        for(Song existingSong: songs){
           if(existingSong.getSongId().equals(song.getSongId())){
               System.out.println("Song Already Exist..!");
               return;
           }
        }
        songs.add(song);
        System.out.println("Song Successfully Added..!");
    }

    public void removeSong(String songId){
        for(Song existingSong : songs){
            if(existingSong.getSongId().equals(songId)){
                songs.remove(existingSong);
                System.out.println("Song removed Successfully");
            }
        }
        System.out.println("Song is not present in PlayList !");
    }

    public void displayPlayListObject(){
        System.out.println("PlayList Name:"+ name);
        System.out.println("PlayList Id:"+ playlistId);
        System.out.println("Songs:");
        List<Song>allSongs = getSongs();
        for(Song song: allSongs){
            System.out.println(song.getSongId() + " - "+ song.getTitle());
        }
    }
    public String getPlaylistId() {
        return playlistId;
    }

    public void setPlaylistId(String playlistId) {
        this.playlistId = playlistId;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void setSongs(List<Song> songs) {
        this.songs = songs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
