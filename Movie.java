import java.util.ArrayList;

public class Movie extends Media {

    private int duration;

    public Movie() {

    }

    public Movie(String title, String auteur, String ISBN, int price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void watch(User user) {
        user.getPurchaseMediaList().add(this);
        System.out.println(user.getUsername() + " is watching " + getTitle());
    }

    public ArrayList<Movie> recommenSimilarMovies(ArrayList<Movie> movieCatalog) {
        ArrayList<Movie> similar = new ArrayList<>();
        for (Movie m : movieCatalog) {
            if (m != this && m.getAuteur().equalsIgnoreCase(getAuteur())) {
                similar.add(m);
            }
        }
        return similar;
    }

    public String getMediaType() {
        if (duration >= 120) {
            return "Long Movie";
        } else {
            return "Movie";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", duration=" + duration + " min";
    }
}
