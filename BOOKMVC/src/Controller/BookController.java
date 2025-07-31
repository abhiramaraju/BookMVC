package Controller;

import java.util.*;

import model.Book;

public class BookController {
    public ArrayList<Book> books = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void addBook() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Author: ");
        String author = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        sc.nextLine();
        books.add(new Book(id, title, author, price));
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book book : books) {
            book.display();
            System.out.println();
        }
    }

    public void updateBook() {
        System.out.print("Enter Book ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Book book : books) {
            if (book.getId() == id) {
                System.out.print("New Title: ");
                book.setTitle(sc.nextLine());
                System.out.print("New Author: ");
                book.setAuthor(sc.nextLine());
                System.out.print("New Price: ");
                book.setPrice(sc.nextDouble());
                sc.nextLine();
                System.out.println("Book updated.");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void deleteBook() {
        System.out.print("Enter Book ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();
        Iterator<Book> iterator = books.iterator();
        while (iterator.hasNext()) {
            Book book = iterator.next();
            if (book.getId() == id) {
                iterator.remove();
                System.out.println("Book deleted.");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void totalCost() {
        double total = 0;
        for (Book book : books) {
            total += book.getPrice();
        }
        System.out.println("Total cost: ₹" + total);
    }
}
