package src.classes;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class transaction {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    private final String transactionId;
    private final String bookId;
    private final String userId;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public transaction(String transactionId, String bookId, String userId,
                       LocalDate borrowDate, LocalDate dueDate) {
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.userId = userId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public String getTransactionId() { return transactionId; }
    public String getBookId() { return bookId; }
    public String getUserId() { return userId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isReturned() { return returnDate != null; }

    public void markReturned() {
        if (isReturned()) throw new IllegalStateException("This transaction is already closed.");
        returnDate = LocalDate.now();
    }

    public boolean isOverdue() {
        LocalDate comparisonDate = (returnDate == null) ? LocalDate.now() : returnDate;
        return comparisonDate.isAfter(dueDate);
    }

    public long getDaysOverdue() {
        LocalDate comparisonDate = (returnDate == null) ? LocalDate.now() : returnDate;
        return isOverdue() ? ChronoUnit.DAYS.between(dueDate, comparisonDate) : 0;
    }

    public void displayTransaction(String bookTitle, String borrowerName) {
        System.out.println();
        System.out.println(format("Transaction ID", transactionId));
        System.out.println(format("Borrower ID", userId));
        System.out.println(format("Borrower Name", borrowerName));
        System.out.println(format("Book ID", bookId));
        System.out.println(format("Book Title", bookTitle));
        System.out.println(format("Borrow Date", borrowDate.format(DATE_FORMAT)));
        System.out.println(format("Due Date", dueDate.format(DATE_FORMAT)));
        System.out.println(format("Return Date",
                returnDate == null ? "Not yet returned" : returnDate.format(DATE_FORMAT)));
        System.out.println(format("Status",
                isReturned() ? "Returned" : (isOverdue() ? "Overdue" : "Borrowed")));
    }

    private static String format(String label, String value) {
        return String.format("%-14s : %s", label, value);
    }
}
