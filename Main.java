import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Store store = new Store();
        // create media.
        Book book1 = new Book("book 1", "auteur 1", "111", 100, 5 , "");

        Novel novel = new Novel("novel book", "auteur 1", "112", 100, 5, " ", "NN");

        Media media1 = new Media("title1", "auteur 2", "222", 200);

        AcademicBook academic = new AcademicBook("java book", "auteur 3", "333", 300, 1," " ,"Programming language");

        Movie movie1 = new Movie("movie 1", "auteur 1", "444", 40, 149);
        Movie movie2 = new Movie("movie 2", "auteur 1", "555", 50, 90);

        Music music1 = new Music("music1", "auteur 1", "666", 60, "artist");
        Music music2 = new Music("music2", "auteur 2", "777", 5, "artist");

        // Add media to store
        store.addMedia(book1);
        store.addMedia(novel);
        store.addMedia(media1);
        store.addMedia(academic);
        store.addMedia(movie1);
        store.addMedia(movie2);
        store.addMedia(music1);
        store.addMedia(music2);

        // Create and Add new user
        User noor = new User("noor", "noor@gmail.com");
        User ahmed = new User("Ahmed", "ahmed@gmail.com");
        store.addUser(noor);
        store.addUser(ahmed);

        System.out.println("----- Store at start -----");
        store.displayUser();
        store.displayMedia();

        // Shopping cart
        System.out.println("-----Cart -----");
        noor.addToCart(book1);
        noor.addToCart(movie1);
        noor.addToCart(music1);
        noor.removeFromCart(music1);
        noor.checkOut();
        System.out.println("book 1 stock: " + book1.getStock());
        noor.checkOut();

        //Stock
        System.out.println("-----Stock -----");
        academic.purchase(noor);
        academic.purchase(ahmed);
        academic.restock(3);
        academic.purchase(ahmed);

        // reviews
        System.out.println("------Reviews ------");
        System.out.println(novel.getTitle() + ": " + novel.getMediaType() + ", avg = " + novel.getAverageRating());
        novel.addReview(new Review("noor", 5, "Amazing"));
        novel.addReview(new Review("Ahmed", 4, "Good"));
        System.out.println(novel.getTitle() + ": " + novel.getMediaType() + ", avg = " + novel.getAverageRating() + ", bestseller? " + novel.isBestseller());
        book1.addReview(new Review("noor", 3, "OK"));
        System.out.println(book1.getTitle() + ": " + book1.getMediaType() + ", avg = " + book1.getAverageRating());
        academic.addReview(new Review("Ahmed", 5, "Useful"));
        System.out.println(academic.getTitle() + ": " + academic.getMediaType());

        // movies
        System.out.println("------ Movies ------");
        movie2.watch(ahmed);
        System.out.println(movie1.getTitle() + ": " + movie1.getMediaType());
        System.out.println(movie2.getTitle() + ": " + movie2.getMediaType());
        ArrayList<Movie> movies = new ArrayList<>();
        movies.add(movie1);
        movies.add(movie2);
        System.out.println("Similar to movie 1: " + movie1.recommenSimilarMovies(movies));

        // music
        System.out.println("----- Music -----");
        music2.listen(noor);
        System.out.println(music1.getTitle() + ": " + music1.getMediaType());
        System.out.println(music2.getTitle() + ": " + music2.getMediaType());
        ArrayList<Music> songs = new ArrayList<>();
        songs.add(music1);
        songs.add(music2);
        System.out.println("Playlist: " + music1.generalPlayList(songs));

        // search
        System.out.println("----- Search -----");
        Book found = store.searchBook("book 1");
        System.out.println(found != null ? "Found: " + found : "book 1: Not found");
        Book notFound = store.searchBook("Harry Potter");
        System.out.println(notFound != null ? "Found: " + notFound : "Harry Potter: Not found");

        // final status
        //System.out.println("------Store at end ------");
        //store.displayUser();
        //store.displayMedia();
    }
}
