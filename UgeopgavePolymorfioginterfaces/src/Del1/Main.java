package Del1;
public class Main {
    public static void main(String[] args) {

        Song a = new Song("Mariehønen Evig Glad", 222, "Lise lotte");
        Song b = new Song("Billie Jean",180, "Michael Jackson");
        Podcast c = new Podcast("Tech Talk", 3600, "Anders");
        Podcast d = new Podcast("True Crime Daily", 2700, "Maria");
        Audiobook e = new Audiobook("Harry Potter", 7200, "J.K. Rowling");
        Audiobook f = new Audiobook("Dune", 9000, "Frank Herbert");

        MediaPlayer player = new MediaPlayer();
        player.add(a);
        player.add(b);
        player.add(c);
        player.add(d);
        player.add(e);
        player.add(f);

        player.printPlaylist();
        player.playAll();
        System.out.println("Samlet spilletid: " + player.getTotalDuration() + "s");
    }
    }
