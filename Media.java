public class Media {

    private String title;
    private String auteur;
    private String ISBN;
    private int price;

    public Media() {

    }

    public Media(String title, String auteur, String ISBN, int price) {
        this.title = title;
        this.auteur = auteur;
        this.ISBN = ISBN;
        this.price = price;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    // return media.
    public String getMediaType() {
        return "Media";
    }

    @Override
    public String toString() {
        return getMediaType() + " [title=" + title + ", auteur=" + auteur + ", ISBN=" + ISBN + ", price=" + price + "]";
    }
}
