package LowLevelDesign.Service;

import LowLevelDesign.Models.Playlist;
import LowLevelDesign.Models.Song;
import LowLevelDesign.Models.User;

import java.util.HashMap;
import java.util.Map;

public class PlaylistService {
    private Map<String, Playlist>playlistMap;

    public PlaylistService(){
        this.playlistMap = new HashMap<>();
    }

    //Create Playlist
    public void createPlayList(User user, String playlistId, String playlistName){
        if(playlistMap.containsKey(playlistId)){
            System.out.println("Playlist Already Exists..!");
            return;
        }

        Playlist playlist = new Playlist(playlistId,playlistName);
        playlistMap.put(playlistId,playlist);
        user.addPlaylist(playlist);

        System.out.println("Playlist Created Successfully..!");
    }

    //Add Song to PlayList
    public void addSongToPlayList(String playListId, Song song){
        Playlist playlist = playlistMap.get(playListId);
        if(playlist == null){
            System.out.println("Playlist Not Found..");
            return;
        }

        playlist.addSong(song);
    }

    //Remove Song from PlayList
    public void removeSongFromPlayList(String playListId, String songId){
        Playlist playlist = playlistMap.get(playListId);
        if(playlist == null){
            System.out.println("Playlist Not Found..");
            return;
        }

        playlist.removeSong(songId);
    }

    //Get PlayList
    public Playlist getPlayList(String playListId){
        return playlistMap.get(playListId);
    }

    //Display PlayList
    public void displayPlayList(String playListId){
        Playlist playlist = playlistMap.get(playListId);
        if(playlist==null) {
            System.out.println("PlayList Not Found..!");
            return;
        }
        playlist.displayPlayListObject();
    }

}
