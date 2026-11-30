package src.classes;

public class book {
    private final String bookId;
    private String title;
    private String author;
    private String category;
    private boolean available;

    public book(String bookId, String title, String author, String category) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.available = true;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public boolean isAvailable() { return available; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setCategory(String category) { this.category = category; }
    public void setAvailable(boolean available) { this.available = available; }

    public void displayBook() {
        System.out.println(format("Book ID", bookId));
        System.out.println(format("Title", title));
        System.out.println(format("Author", author));
        System.out.println(format("Category", category));
        System.out.println(format("Status", available ? "Available" : "Borrowed"));
        System.out.println();
    }

    private static String format(String label, String value) {
        return String.format("%-8s : %s", label, value);
    }
}
