package LowLevelDesign.Models;

import java.util.ArrayList;
import java.util.List;

//It is a user's Collection of Songs
public class Library {
    private List<Song>songs;

    public Library(){
        this.songs = new ArrayList<>();
    }

    public List<Song> getSongs() {
        return songs;
    }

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

    public void displayLibrary(){
        System.out.println("My Music Library:");

        for (Song song : songs) {
            System.out.println(song.getTitle());
        }

    }
}
