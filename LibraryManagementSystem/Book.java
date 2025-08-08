import java.util.ArrayList;

public class Book {
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void setIssued(boolean issued) {
        isIssued = issued;
    }

    @Override
    public String toString() {
        return title + " by " + author + (isIssued ? " (Issued)" : " (Available)");
    }

    // ✅ main method to demonstrate adding and showing 5 books
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();

        // Add 5 books
        books.add(new Book("1:Java Programming", "James Gosling"));
        books.add(new Book("2:Effective Java", "Joshua Bloch"));
        books.add(new Book("3:Clean Code", "Robert C. Martin"));
        books.add(new Book("4:Data Structures", "Narasimha Karumanchi"));
        books.add(new Book("5:Head First Java", "Kathy Sierra"));

        // Print all books
        System.out.println("List of Books:");
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
