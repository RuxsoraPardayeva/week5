public class LibrarySystem {
    private Book b;
    private Professor p;
    public LibrarySystem(Professor p, Book b){
        this.b=b;
        this.p=p;
    }
    public void checkout(Professor p , Book b){
        System.out.println(p+" has checked out "+b+" for research");
    }
}
