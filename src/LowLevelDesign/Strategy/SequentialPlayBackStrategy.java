package LowLevelDesign.Strategy;

import LowLevelDesign.Models.Song;

import java.util.List;

public class SequentialPlayBackStrategy implements PlayBackStrategy{
    @Override
    public int getNextIndex(List<Song> songs, int currentIndex) {
        if(currentIndex < songs.size()-1)  //valid index
            return currentIndex + 1;

        return -1;
    }

    @Override
    public int getPreviousIndex(List<Song> songs, int currentIndex) {
        if(currentIndex > 0)
            return currentIndex-1;

        return -1;
    }
}
