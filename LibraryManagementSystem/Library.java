import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();

        // ✅ Add 5 default books
        books.add(new Book("Java Programming", "James Gosling"));
        books.add(new Book("Effective Java", "Joshua Bloch"));
        books.add(new Book("Clean Code", "Robert C. Martin"));
        books.add(new Book("Data Structures", "Narasimha Karumanchi"));
        books.add(new Book("Head First Java", "Kathy Sierra"));

        // ✅ Add 5 default users
        users.add(new User("Alice", 101));
        users.add(new User("Bob", 102));
        users.add(new User("Charlie", 103));
        users.add(new User("David", 104));
        users.add(new User("Eva", 105));
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getName());
    }

    public void issueBook(String bookTitle, int userId) {
        Book book = findBook(bookTitle);
        User user = findUser(userId);

        if (book == null) {
            System.out.println("Book not found.");
        } else if (user == null) {
            System.out.println("User not found.");
        } else if (book.isIssued()) {
            System.out.println("Book is already issued.");
        } else {
            book.setIssued(true);
            System.out.println("Book issued to " + user.getName());
        }
    }

    public void returnBook(String bookTitle) {
        Book book = findBook(bookTitle);
        if (book == null) {
            System.out.println("Book not found.");
        } else if (!book.isIssued()) {
            System.out.println("Book was not issued.");
        } else {
            book.setIssued(false);
            System.out.println("Book returned successfully.");
        }
    }

    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("Books in Library:");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void listUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        System.out.println("Registered Users:");
        for (User u : users) {
            System.out.println(u);
        }
    }

    private Book findBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    private User findUser(int id) {
        for (User u : users) {
            if (u.getUserId() == id) {
                return u;
            }
        }
        return null;
    }
}
