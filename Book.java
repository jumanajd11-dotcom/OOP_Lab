import java.util.ArrayList;

public class Book extends Media {

    private int stock;

    //Review array list
    ArrayList<Review> review = new ArrayList<>();

    public Book() {

    }

    public Book(String title, String auteur, String ISBN, int price, int stock,String review) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public void setReview(ArrayList<Review> review) {
        this.review = review;
    }

    public ArrayList<Review> getReview() {
        return review;
    }

    // to add element in array
    public void addReview(Review r) {
        review.add(r);
    }

    // to get average rating.
    public double getAverageRating() {
        if (review.size() == 0) {
            return 0;
        }
        double sum = 0;
        for (Review r : review) { // for each
            sum += r.getRating();
        }
        return sum / review.size();
    }


    public void purchase(User user) {
        if (stock > 0) {
            user.getPurchaseMediaList().add(this);
            stock--;
            System.out.println(user.getUsername() + " purchased " + getTitle() + ". Stock left: " + stock);
        } else {
            System.out.println("Sorry, " + getTitle() + " is out of stock.");
        }
    }

    public boolean isBestseller() {
        return getAverageRating() >= 4.5;
    }

    public void restock(int quantity) {
        if (quantity > 0) {
            stock += quantity;
            System.out.println(getTitle() + " restocked by " + quantity + ". New stock: " + stock);
        } else {
            System.out.println("Quantity must be more than 0.");
        }
    }

    @Override
    public String getMediaType() {
        if (getAverageRating() >= 4.5) {
            return "Bestselling Book";
        } else {
            return "Book";
        }
    }

    @Override
    public String toString() {
        return super.toString() + " stock=" + stock + ", averageRating=" + getAverageRating();
    }
}
