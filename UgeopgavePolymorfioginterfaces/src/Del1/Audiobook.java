package Del1;

public class Audiobook extends MediaItem implements Playable {
    String author;
    public Audiobook(String title, int duationSeconds, String author){
        super(title, duationSeconds);
        this.author = author;
    }

    @Override
    public void play(){
        System.out.println("Afspiller lydbog: " + title + " af: " + author + "("+ durationSeconds+")");
    }

}

