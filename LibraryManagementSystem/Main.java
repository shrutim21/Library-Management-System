import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Library Menu ====");
            System.out.println("1. List Books");
            System.out.println("2. List Users");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    library.listBooks();
                    break;
                case 2:
                    library.listUsers();
                    break;
                case 3:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter user ID: ");
                    int userId = sc.nextInt();
                    library.issueBook(title, userId);
                    break;
                case 4:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    library.returnBook(returnTitle);
                    break;
                case 5:
                    System.out.println("Thank You!!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
