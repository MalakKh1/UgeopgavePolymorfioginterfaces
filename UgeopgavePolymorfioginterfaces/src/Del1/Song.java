package Del1;

public class Song extends MediaItem implements Playable {
    String artist;

    Song(String title, int durationSeconds, String artist){
        super(title, durationSeconds);
        this.artist = artist;
    }

    @Override
    public void play(){
        System.out.println("♪ Afspiller: " + title + " af: " + artist + "("+ durationSeconds+")");
    }

}
