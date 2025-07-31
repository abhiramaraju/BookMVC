package View;

import Controller.BookController;
import java.util.Scanner;

public class BookView {
    public void start() {
        BookController controller = new BookController();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Book Management ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Total Cost");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> controller.addBook();
                case 2 -> controller.viewBooks();
                case 3 -> controller.updateBook();
                case 4 -> controller.deleteBook();
                case 5 -> controller.totalCost();
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 6);

        sc.close();
    }
}
