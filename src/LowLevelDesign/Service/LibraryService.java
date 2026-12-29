package LowLevelDesign.Service;

/*
1. Add songs to a user's library.
2. Remove songs.
3. Retrieve all songs from a user's library.
4. Display library contents.
 */

import LowLevelDesign.Models.Library;
import LowLevelDesign.Models.Song;
import LowLevelDesign.Models.User;

import java.util.List;

public class LibraryService {

    //add song to Library
    public void addSongToLibrary(User user, Song song){
        Library library = user.getLibrary();
        library.addSong(song);
    }

    //Remove song from Library
    public void removeSongFromLibrary(User user,String songId){
        Library library= user.getLibrary();
        library.removeSong(songId);
    }

    //Get all songs from Library
    public List<Song> getAllSongs(User user){
        return user.getLibrary().getSongs();
    }

    public void displayLibrary(User user){
        user.getLibrary().displayLibrary();
    }
}
