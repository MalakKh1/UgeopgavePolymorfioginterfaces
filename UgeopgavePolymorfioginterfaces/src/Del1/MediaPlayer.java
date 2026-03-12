package Del1;

import java.util.ArrayList;

public class MediaPlayer {
    ArrayList<Playable>playables;

    public MediaPlayer(){
        this.playables = new ArrayList<Playable>();
    }

    public void add(Playable item){
        playables.add(item);
    }
public void playAll(){
        for (Playable item : playables){
            item.play();
        }
}

public int getTotalDuration(){
    int totalDuration = 0;
    for (Playable item : playables) {
        totalDuration = totalDuration + item.getDurationSeconds();
    }
    return totalDuration;

    }

    public void printPlaylist(){
        System.out.println("---" + "Playlyst " +playables.size() + "---");
        for (Playable item: playables)
        System.out.println("Title: " + item.getTitle() + " Spilletid: " + item.getDurationSeconds() );
    }
}




