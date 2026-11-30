package src.classes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class library {
    private final List<book> books = new ArrayList<>();
    private final List<user> users = new ArrayList<>();
    private final List<transaction> transactions = new ArrayList<>();
    private int nextTransactionNumber = 1;
    private static final int LOAN_PERIOD_DAYS = 7;

    public void addBook(book book) {
        if (findBook(book.getBookId()) != null)
            throw new IllegalArgumentException("Duplicate book ID.");
        books.add(book);
    }

    public book findBook(String id) {
        for (book book : books)
            if (book.getBookId().equalsIgnoreCase(id)) return book;
        return null;
    }

    public void deleteBook(String id) {
        book book = findBook(id);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Cannot delete a book that is currently borrowed.");
            return;
        }
        books.remove(book);
        System.out.println("Book deleted successfully.");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        for (book book : books) book.displayBook();
    }

    /** Searches every field: book ID, title, author, and category. */
    public List<book> searchBooks(String keyword) {
        List<book> results = new ArrayList<>();
        String key = keyword.toLowerCase();
        for (book book : books) {
            boolean match = book.getBookId().equalsIgnoreCase(keyword)
                    || book.getTitle().toLowerCase().contains(key)
                    || book.getAuthor().toLowerCase().contains(key)
                    || book.getCategory().toLowerCase().contains(key);
            if (match) results.add(book);
        }
        return results;
    }

    public void addUser(user user) {
        if (findUser(user.getUserId()) != null)
            throw new IllegalArgumentException("Duplicate user ID.");
        users.add(user);
    }

    public user findUser(String id) {
        for (user user : users)
            if (user.getUserId().equalsIgnoreCase(id)) return user;
        return null;
    }

    public void displayUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        for (user user : users) user.displayUserInfo();
    }

    public transaction borrowBook(book book, user user) {
        if (!book.isAvailable())
            throw new IllegalStateException("Book Not Available.");
        book.setAvailable(false);

        LocalDate today = LocalDate.now();
        String transactionId = String.format("T%03d", nextTransactionNumber++);
        transaction transaction = new transaction(
                transactionId, book.getBookId(), user.getUserId(),
                today, today.plusDays(LOAN_PERIOD_DAYS));
        transactions.add(transaction);
        return transaction;
    }

    public transaction returnBook(String bookId, String userId) {
        book book = findBook(bookId);
        if (book == null)
            throw new IllegalArgumentException("Book not found.");
        if (findUser(userId) == null)
            throw new IllegalArgumentException("Borrower not found.");

        transaction transaction = findActiveTransaction(bookId, userId);
        if (transaction == null)
            throw new IllegalStateException("No active borrowing record found for this book and borrower.");

        transaction.markReturned();
        book.setAvailable(true);
        return transaction;
    }

    private transaction findActiveTransaction(String bookId, String userId) {
        for (transaction transaction : transactions) {
            if (!transaction.isReturned()
                    && transaction.getBookId().equalsIgnoreCase(bookId)
                    && transaction.getUserId().equalsIgnoreCase(userId)) {
                return transaction;
            }
        }
        return null;
    }

    public void displayTransactions() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("           TRANSACTION RECORDS");
        System.out.println("========================================");
        if (transactions.isEmpty()) {
            System.out.println("\nNo transactions recorded.");
            return;
        }
        for (transaction transaction : transactions) {
            book book = findBook(transaction.getBookId());
            user user = findUser(transaction.getUserId());
            transaction.displayTransaction(
                    book == null ? "(book removed)" : book.getTitle(),
                    user == null ? "(borrower removed)" : user.getName());
        }
    }
}
