import java.util.ArrayList;

public class User {
    private String name;
    private int userId;

    public User(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public int getUserId() {
        return userId;
    }

    @Override
    public String toString() {
        return "User: " + name + " (ID: " + userId + ")";
    }

    // ✅ Main method to add and display 5 users
    public static void main(String[] args) {
        ArrayList<User> users = new ArrayList<>();

        // Add 5 users
        users.add(new User("Alice", 101));
        users.add(new User("Bob", 102));
        users.add(new User("Charlie", 103));
        users.add(new User("David", 104));
        users.add(new User("Eva", 105));

        // Display users
        System.out.println("List of Users:");
        for (User user : users) {
            System.out.println(user);
        }
    }
}
