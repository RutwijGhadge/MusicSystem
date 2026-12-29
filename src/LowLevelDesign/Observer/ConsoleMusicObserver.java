package LowLevelDesign.Observer;

public class ConsoleMusicObserver implements MusicObserver{

    @Override
    public void onPlayBackEvent(String event, String songName) {
        System.out.print("Notification:"+ event + " - "+ songName);
    }
}
