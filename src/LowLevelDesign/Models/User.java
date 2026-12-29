package LowLevelDesign.Models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String name;
    private String email;

    private Library library;
    private List<Playlist>playlists;  //can maintain multiple playlists

    public User(String userId, String email, String name) {
        this.userId = userId;
        this.email = email;
        this.name = name;

        this.playlists = new ArrayList<>();
        this.library = new Library();
    }

    public void createPlaylist(String playListId, String name){
        Playlist playlist = new Playlist(playListId,name);
        playlists.add(playlist);

       System.out.println("Playlist Created Successfully!!");
    }

    public void addPlaylist(Playlist playlist){
        playlists.add(playlist);
    }

    public List<Playlist> getPlaylists() {
        return playlists;
    }

    public void setPlaylists(List<Playlist> playlists) {
        this.playlists = playlists;
    }

    public Library getLibrary() {
        return library;
    }

    public void setLibrary(Library library) {
        this.library = library;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
