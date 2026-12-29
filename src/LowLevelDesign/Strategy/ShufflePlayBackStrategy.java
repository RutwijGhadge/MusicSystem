package LowLevelDesign.Strategy;

import LowLevelDesign.Models.Song;

import java.util.List;
import java.util.Random;

public class ShufflePlayBackStrategy implements PlayBackStrategy{

    private Random random = new Random();

    @Override
    public int getNextIndex(List<Song> songs, int currentIndex) {
        if(songs.size() <= 1)  //only 1 song in the playlist
            return -1;

        int nextIndex;
        do{
            nextIndex = random.nextInt(songs.size());
        }while (nextIndex==currentIndex);

        return nextIndex;
    }

    @Override
    public int getPreviousIndex(List<Song> songs, int currentIndex) {
        return getNextIndex(songs,currentIndex);
    }
    //for production system ,for previous index- we will keep track of all the indexes generated with the Random
}
