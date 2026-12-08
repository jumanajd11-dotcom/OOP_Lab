import java.util.ArrayList;

public class Store {

    private ArrayList<User> user = new ArrayList<>();
    private ArrayList<Media> media = new ArrayList<>();

    public Store() {

    }

    public Store(ArrayList<User> user, ArrayList<Media> media) {
        this.user = user;
        this.media = media;
    }

    public void setUser(ArrayList<User> user) {
        this.user = user;
    }

    public ArrayList<User> getUser() {
        return user;
    }

    public void setMedia(ArrayList<Media> media) {
        this.media = media;
    }

    public ArrayList<Media> getMedia() {
        return media;
    }

    //add user to the list.
    public void addUser(User u) {
        user.add(u);
    }

    //display a list of register user.
    public void displayUser() {
        System.out.println("User: ");
        for (User u : user) {
            System.out.println(u);
        }
    }

    //add media to the list.
    public void addMedia(Media m) {
        media.add(m);
    }

    //display a list of available media.
    public void displayMedia() {
        System.out.println("Media: ");
        for (Media m : media) {
            System.out.println(m);
        }
    }

    public Book searchBook(String title) {
        for (Media m : media) {
            if (m instanceof Book && m.getTitle().equalsIgnoreCase(title)) {
                return (Book) m;
            }
        }
        return null;
    }
}
