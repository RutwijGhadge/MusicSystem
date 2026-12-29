package LowLevelDesign.Player;

import LowLevelDesign.Models.Playlist;
import LowLevelDesign.Models.Song;
import LowLevelDesign.Observer.MusicObserver;
import LowLevelDesign.Strategy.PlayBackStrategy;
import LowLevelDesign.Strategy.SequentialPlayBackStrategy;

import java.util.ArrayList;
import java.util.List;

public class MusicPlayer {
    private Song currentSong;
    private List<Song> currentPlaylist;
    private int currentIndex;
    private boolean isPlaying;
    private boolean isPaused;
    private static volatile MusicPlayer instance = null;
    private final PlayBackStrategy playBackStrategy;
    private List<MusicObserver>observers;

    private MusicPlayer(){
        this.currentIndex =-1;
        this.currentPlaylist = new ArrayList<>();
        this.isPlaying = false;
        this.isPaused = false;
        playBackStrategy = new SequentialPlayBackStrategy();
        observers = new ArrayList<>();
    }

    private static synchronized MusicPlayer getInstance(){
        if(instance == null){
            synchronized (MusicPlayer.class){
                if(instance==null)
                    instance=new MusicPlayer();
            }
        }
        return instance;
    }

    public void addObserver(MusicObserver observer){
        observers.add(observer);
    }

    public void removeObserver(MusicObserver observer){
        observers.remove(observer);
    }

    //Notify all Observers
    private void notifyObservers(String event){
        String songName = "No Song";
        if(currentSong != null){
            songName = currentSong.getTitle();
        }
        for(MusicObserver observer: observers){
            observer.onPlayBackEvent(event,songName);
        }
    }

    public void setPlayBackStrategy(PlayBackStrategy playBackStrategy){
        if(playBackStrategy == null){
            throw new IllegalArgumentException("Strategy cannot be null.");
        }
        instance.setPlayBackStrategy(new SequentialPlayBackStrategy());
    }

    public PlayBackStrategy getPlayBackStrategy() {
        return playBackStrategy;
    }

    //Play a PlayList
    public void playPlayList(Playlist playlist){
        if(playlist==null || playlist.getSongs().isEmpty()){
            System.out.println("Playlist is Empty");
            return;
        }
        currentPlaylist = playlist.getSongs();
        currentIndex = 0;
        playCurrentSong();
    }

    private void playCurrentSong(){
        if(currentIndex <0 || currentIndex>= currentPlaylist.size()){
            System.out.println("No song available to play");
            return;
        }

        currentSong = currentPlaylist.get(currentIndex);
        isPlaying = true;
        isPaused = false;

        notifyObservers("Playing song..");
        System.out.println("Now Playing:"+ currentSong);
        System.out.println("Artist:"+ currentSong.getArtist());
    }

    public void pause(){
        if(!isPlaying){
            System.out.println("No song is Playing to pause");
            return;
        }

        isPlaying = false;
        isPaused = true;
        notifyObservers("Song Paused..");      //observers get notified
        System.out.println(currentSong + " is paused.");
    }

    public void resume(){
        if(!isPaused){
            System.out.println("No song is paused , invalid call to resume");
            return;
        }

        isPaused = false;
        isPlaying = true;
        notifyObservers("Resume Song..");
        System.out.println( currentSong + " is resumed.");
    }

    public void next(){
        if(currentPlaylist.isEmpty()){
            System.out.println("PlayList is Empty.");
            return;
        }

        if(currentIndex>= currentPlaylist.size()-1){
            System.out.println("playlist ends , no next song available.");
            return;
        }

        currentIndex++;
        playCurrentSong();
    }

    public void previous(){
        if(currentPlaylist.isEmpty()){
            System.out.println("PlayList is Empty.");
            return;
        }

        if(currentIndex==0){
            System.out.println("already playing the 1st song from playlist");
            return;
        }

        currentIndex--;
        playCurrentSong();
    }

    public void stop(){
        if(currentSong == null) {
            System.out.println("No song to Stop..!");
            return;
        }

        isPlaying = false;
        isPaused = false;
        currentSong = null;
        currentIndex = -1;

        currentPlaylist.clear();
        notifyObservers("PlayList Stopped..");
        System.out.println("PlayList Stopped !");
    }

    public Song getCurrentSong(){
        return currentSong;
    }

    public boolean isPlaying(){
        return isPlaying;
    }

    public boolean isPaused(){
        return isPaused;
    }

}
