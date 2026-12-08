import java.util.ArrayList;

public class Music extends Media {
    String artist;

    public Music() {

    }

    public Music(String title, String auteur, String ISBN, int price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void listen(User user) {
        System.out.println(user.getUsername() + " is listening to " + getTitle() + " by " + artist);
    }


    public ArrayList<Music> generalPlayList(ArrayList<Music> musicCatalog) {
        ArrayList<Music> playList = new ArrayList<>();
        for (Music m : musicCatalog) {
            if (m.getArtist().equalsIgnoreCase(artist)) {
                playList.add(m);
            }
        }
        return playList;
    }

    public String getMediaType() {
        if (getPrice() >= 10) {
            return "Premium Music";
        } else {
            return "Music";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", artist=" + artist;
    }
}
