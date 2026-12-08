import java.util.ArrayList;

public class User {

    private String username;
    private String email;
    private ArrayList<Media> purchaseMediaList = new ArrayList<>();
    private ArrayList<Media> shoppingCartMedia = new ArrayList<>();

    public User(){

    }

    public User(String username, String email){
        this.username=username;
        this.email=email;

    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setPurchaseMediaList(ArrayList<Media> purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public ArrayList<Media> getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public void setShoppingCartMedia(ArrayList<Media> shoppingCartMedia) {
        this.shoppingCartMedia = shoppingCartMedia;
    }

    public ArrayList<Media> getShoppingCartMedia() {
        return shoppingCartMedia;
    }

    public void addToCart(Media media){
        shoppingCartMedia.add(media);
        System.out.println(media.getTitle() + " added to " + username + " cart.");
    }

    public void removeFromCart(Media media){
       // shoppingCartMedia.remove(media);
        if (shoppingCartMedia.remove(media)) {
            System.out.println(media.getTitle() + " removed from " + username + " cart.");
        } else {
            System.out.println(media.getTitle() + " is not in the cart.");
        }
    }

    public void checkOut(){
        if (shoppingCartMedia.size() == 0) { // length of array
            System.out.println("Cart is empty.");
            return;
        }
        for (Media media : shoppingCartMedia) {
            if (media instanceof Book) {
                ((Book) media).purchase(this); // adds to purchased list and decreases stock
            } else {
                purchaseMediaList.add(media);
                System.out.println(username + " purchased " + media.getTitle());
            }
        }
        shoppingCartMedia.clear();
        System.out.println("Checkout completed.");
    }

    @Override
    public String toString() {
        return "User [username=" + username + ", email=" + email + ", purchased=" + purchaseMediaList.size() + "]";
    }
}
