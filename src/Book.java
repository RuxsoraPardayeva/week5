public class Book {
    private String title;
    private String author;
    public Book(String title , String author){
        this.author=author;
        this.title=title;
    }
    @Override
    public String toString(){
        return title;
    }
}
