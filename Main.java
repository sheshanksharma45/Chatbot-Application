package ChatApp;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ChatRoom room = new ChatRoom("General", 100);

        System.out.print("Enter number of users: ");
        int n = sc.nextInt();
        sc.nextLine();

        user[] users = new user[n];

        // Create Users
        for (int i = 0; i < n; i++) {
            System.out.print("Enter username " + (i + 1) + ": ");
            String name = sc.nextLine();
            users[i] = new user(name);
        }

        int choice;

        do {
            System.out.println("\n1. Send Message");
            System.out.println("2. View Chat");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Select user (0-" + (n - 1) + "): ");
                    int u = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter message: ");
                    String msg = sc.nextLine();

                    room.sendMessage(users[u], msg);
                    break;

                case 2:
                    room.displayChat();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}