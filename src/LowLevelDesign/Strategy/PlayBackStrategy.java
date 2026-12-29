package LowLevelDesign.Strategy;

import LowLevelDesign.Models.Song;

import java.util.List;

public interface PlayBackStrategy {
    int getNextIndex(List<Song> songs,int currentIndex);
    int getPreviousIndex(List<Song>songs,int currentIndex);
}
