package LowLevelDesign.Service;

import LowLevelDesign.Models.Song;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SongService {
    private Map<String, Song>songMap;

    public SongService(){
        this.songMap = new HashMap<>();
    }

    public void addSong(Song song){
        if(songMap.containsKey(song.getSongId())) {
            System.out.println("Song Already Present!");
            return;
        }
        songMap.put(song.getSongId(),song);
    }

    public Song getSong(String songId){
        return songMap.get(songId);
    }

    //search songs by Title
    public List<Song> searchSong(String title){
        List<Song> result = new ArrayList<>();
        for(Song song : songMap.values()){
            if(song.getTitle().toLowerCase().contains(title.toLowerCase())){
                result.add(song);
            }
        }
        return result;
    }

    //Get all Songs
    public List<Song> getAllSongs(){
        return new ArrayList<>(songMap.values());
    }
}
