package src;

import src.classes.*;
import src.classes.user.*;
import src.util.errorhandler;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;


public class LibraLink {
    private static final Scanner input = new Scanner(System.in);
    private static final library library = new library();
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    public static void main(String[] args) {
        seedSampleData();

        boolean running = true;
        while (running) {
            System.out.println("\n========================================");
            System.out.println("         LIBRALINK LIBRARY SYSTEM");
            System.out.println("    Smart Library Book Borrowing System");
            System.out.println("========================================");
            System.out.println();
            System.out.println("[1] Book Management");
            System.out.println("[2] Search Book");
            System.out.println("[3] Borrow Book");
            System.out.println("[4] Return Book");
            System.out.println("[5] Borrower Management");
            System.out.println("[6] View Transactions");
            System.out.println("[7] Exit");
            System.out.println();

            int choice = readInt("Enter your choice: ", 1, 7);
            switch (choice) {
                case 1: bookMenu(); break;
                case 2: searchBooks(); break;
                case 3: borrowBook(); break;
                case 4: returnBook(); break;
                case 5: borrowerMenu(); break;
                case 6: library.displayTransactions(); break;
                default:
                    running = false;
                    System.out.println("\n========================================");
                    System.out.println("Thank you for using LibraLink!");
                    System.out.println("========================================");
                    break;
            }
        }
        input.close();
    }

    private static void seedSampleData() {
        library.addBook(new book("B001", "Noli Me Tangere", "Jose Rizal", "Fiction"));
        library.addBook(new book("B002", "El Filibusterismo", "Jose Rizal", "Fiction"));
        library.addBook(new book("B003", "Introduction to Java", "Herbert Schildt", "Programming"));
        library.addBook(new book("B004", "Clean Code", "Robert C. Martin", "Programming"));
        library.addUser(new Student("U001", "Juan Dela Cruz", "09123456789"));
        library.addUser(new Teacher("U002", "Maria Santos", "09987654321"));
        library.addUser(new Staff("U003", "Pedro Reyes", "09112223334"));
        library.addUser(new Librarian("U004", "Ana Garcia", "09223334455"));
    }

    private static void bookMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n========================================");
            System.out.println("            BOOK MANAGEMENT");
            System.out.println("========================================");
            System.out.println("[1] Add Book");
            System.out.println("[2] Update Book");
            System.out.println("[3] Delete Book");
            System.out.println("[4] View All Books");
            System.out.println("[0] Back");
            System.out.println();

            int choice = readInt("Enter your choice: ", 0, 4);
            switch (choice) {
                case 1:
                    String id = readText("Book ID: ");
                    if (library.findBook(id) != null) {
                        System.out.println("That book ID already exists.");
                        break;
                    }
                    String title = readText("Title: ");
                    String author = readText("Author: ");
                    String category = readText("Category: ");
                    library.addBook(new book(id, title, author, category));
                    System.out.println("Book added successfully.");
                    break;
                case 2:
                    book book = library.findBook(readText("Enter Book ID to update: "));
                    if (book == null) {
                        System.out.println("Book not found.");
                        break;
                    }
                    if (!book.isAvailable()) {
                        System.out.println("A borrowed book cannot be edited in this version.");
                        break;
                    }
                    book.setTitle(readText("New title: "));
                    book.setAuthor(readText("New author: "));
                    book.setCategory(readText("New category: "));
                    System.out.println("Book updated successfully.");
                    break;
                case 3:
                    library.deleteBook(readText("Enter Book ID to delete: "));
                    break;
                case 4:
                    library.displayBooks();
                    break;
                default:
                    back = true;
                    break;
            }
        }
    }

    private static void searchBooks() {
        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println("               SEARCH BOOK");
        System.out.println("----------------------------------------");
        String keyword = readText("Enter book title, author, category,\nor book ID: ");
        List<book> results = library.searchBooks(keyword);

        System.out.println();
        System.out.println("Search Results:");
        System.out.println();
        if (results.isEmpty()) {
            System.out.println("No matching books found.");
        } else {
            for (book book : results) book.displayBook();
        }
        System.out.println("----------------------------------------");
        readInt("Enter 0 to return to Main Menu: ");
    }

    private static void borrowBook() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("               BORROW BOOK");
        System.out.println("========================================");
        System.out.println();

        String userId = readText("Enter Borrower ID: ");
        user user = library.findUser(userId);
        if (user == null || user instanceof Librarian) {
            errorhandler.error("Borrower not found. Register a student, teacher, or staff member first.");
            returnToMainMenu();
            return;
        }

        String bookId = readText("Enter Book ID: ");
        book book = library.findBook(bookId);
        if (book == null) {
            errorhandler.error("Book not found.");
            returnToMainMenu();
            return;
        }

        System.out.println();
        System.out.println("Checking book availability...");
        System.out.println();
        System.out.println("Book: " + book.getTitle());
        System.out.println("Status: " + (book.isAvailable() ? "Available" : "Borrowed"));
        System.out.println();

        try {
            transaction transaction = library.borrowBook(book, user);
            System.out.println("Borrow Date: " + transaction.getBorrowDate().format(DATE_FORMAT));
            System.out.println("Due Date   : " + transaction.getDueDate().format(DATE_FORMAT));
            System.out.println();
            System.out.println("Borrowing successful!");
            System.out.println("Transaction recorded successfully.");
        } catch (IllegalStateException ex) {
            errorhandler.error(ex.getMessage());
        }
        returnToMainMenu();
    }

    private static void returnBook() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("               RETURN BOOK");
        System.out.println("========================================");
        System.out.println();

        String userId = readText("Enter Borrower ID: ");
        String bookId = readText("Enter Book ID: ");

        try {
            transaction transaction = library.returnBook(bookId, userId);
            book book = library.findBook(bookId);
            user user = library.findUser(userId);

            System.out.println();
            System.out.println("Transaction found.");
            System.out.println("Book: " + book.getTitle());
            System.out.println("Borrower: " + user.getName());
            System.out.println();
            System.out.println("Checking due date...");
            System.out.println();
            System.out.println("Book returned successfully!");
            System.out.println("Book status updated to: " + (book.isAvailable() ? "Available" : "Borrowed"));
            if (transaction.isOverdue()) {
                System.out.println("This book was returned " + transaction.getDaysOverdue()
                        + " day(s) late.");
            }
        } catch (IllegalArgumentException | IllegalStateException ex) {
            errorhandler.error(ex.getMessage());
        }
        returnToMainMenu();
    }

    private static void borrowerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n========================================");
            System.out.println("          BORROWER MANAGEMENT");
            System.out.println("========================================");
            System.out.println("[1] Add Borrower");
            System.out.println("[2] View All Users");
            System.out.println("[3] Search User by ID");
            System.out.println("[0] Back");
            System.out.println();

            int choice = readInt("Enter your choice: ", 0, 3);
            switch (choice) {
                case 1:
                    String id = readText("User ID: ");
                    if (library.findUser(id) != null) {
                        System.out.println("That user ID already exists.");
                        break;
                    }
                    String name = readText("Full name: ");
                    String contact = readText("Contact information: ");
                    System.out.println("Role: 1. Student  2. Teacher  3. Staff  4. Librarian");
                    int role = readInt("Choose role: ", 1, 4);
                    user user;
                    switch (role) {
                        case 1: user = new Student(id, name, contact); break;
                        case 2: user = new Teacher(id, name, contact); break;
                        case 3: user = new Staff(id, name, contact); break;
                        default: user = new Librarian(id, name, contact); break;
                    }
                    library.addUser(user);
                    System.out.println("User added successfully.");
                    break;
                case 2:
                    library.displayUsers();
                    break;
                case 3:
                    user found = library.findUser(readText("Enter User ID: "));
                    if (found == null) System.out.println("User not found.");
                    else found.displayUserInfo();
                    break;
                default:
                    back = true;
                    break;
            }
        }
    }

    private static void returnToMainMenu() {
        System.out.println();
        System.out.println("----------------------------------------");
        System.out.println("Returning to Main Menu...");
        System.out.println("----------------------------------------");
    }

    private static String readText(String prompt) {
        return errorhandler.readText(input, prompt);
    }

    private static int readInt(String prompt) {
        return errorhandler.readInt(input, prompt);
    }

    private static int readInt(String prompt, int min, int max) {
        return errorhandler.readInt(input, prompt, min, max);
    }
}
