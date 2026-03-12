package Del1;

public class Podcast extends MediaItem implements Playable{
String host;

public Podcast(String title, int duationSeconds, String host){
    super(title, duationSeconds);
    this.host = host;
}

    @Override
    public void play(){
        System.out.println("♪ Afspiller: " + title + " med: " + host + "("+ durationSeconds+")");
    }

}
