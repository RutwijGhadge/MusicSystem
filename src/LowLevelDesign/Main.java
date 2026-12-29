package LowLevelDesign;

import LowLevelDesign.Models.Artist;
import LowLevelDesign.Models.Song;
import LowLevelDesign.Models.User;
import LowLevelDesign.Service.LibraryService;
import LowLevelDesign.Service.PlaylistService;
import LowLevelDesign.Service.SongService;
import LowLevelDesign.Service.UserService;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();
        SongService songService = new SongService();
        PlaylistService playlistService = new PlaylistService();
        LibraryService libraryService = new LibraryService();

        // Create artist
        Artist artist = new Artist(
                "A1",
                "Arijit Singh",
                "Bollywood"
        );

        // Create songs
        Song song1 = new Song(
                "S1",
                "Tum Hi Ho",
                260,
                artist
        );

        Song song2 = new Song(
                "S2",
                "Channa Mereya",
                290,
                artist
        );

        // Register user
        User user = new User(
                "U1",
                "Rahul",
                "rahul@gmail.com"
        );

        userService.registerUser(user);

        // Add songs
        songService.addSong(song1);
        songService.addSong(song2);

        // Create playlist
        playlistService.createPlayList(
                user,
                "P1",
                "My Favourite Songs"
        );

        // Add songs to playlist
        playlistService.addSongToPlayList("P1", song1);
        playlistService.addSongToPlayList("P1", song2);

        // Add songs to library
        libraryService.addSongToLibrary(user, song1);
        libraryService.addSongToLibrary(user, song2);

        // Display playlist
        System.out.println("\n--- PLAYLIST ---");

        playlistService.displayPlayList("P1");

        // Display library
        System.out.println("\n--- LIBRARY ---");
        libraryService.displayLibrary(user);
    }
}