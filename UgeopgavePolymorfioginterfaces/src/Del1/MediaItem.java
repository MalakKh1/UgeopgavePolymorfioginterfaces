package Del1;

abstract class MediaItem {
    String title;
    int durationSeconds;

    MediaItem(String title, int durationSeconds){
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    MediaItem() {
    }

    public String getTitle() {
        return title;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public String toString(){
        return getTitle() + getDurationSeconds();
    }



}
