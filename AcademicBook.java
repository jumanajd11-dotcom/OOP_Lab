public class AcademicBook extends Book{

    private String subject;

    public AcademicBook(){

    }

    public AcademicBook(String title, String auteur, String ISBN, int price,int stock, String review, String subject){
        super(title , auteur , ISBN , price, stock, review);
        this.subject=subject;

    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public String getMediaType(){
        if(getAverageRating() >= 4.5){
            return "Bestselling AcademicBook";
        }
        else{
            return "AcademicBook";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", subject=" + subject;
    }
}
