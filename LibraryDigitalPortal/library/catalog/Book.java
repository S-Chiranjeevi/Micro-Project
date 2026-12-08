package library.catalog;

public class Book extends Item {

    private String author;

    public Book(String ISBN, String title, String author, int year, String mediaType) {
        super(ISBN, title, year, mediaType);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public void display() {
        System.out.println(String.format(
                "%-8s | %-8s | %-8s | %-20s | %-16s | %-6d | %-10s",
                "Book", mediaType, ISBN, title, author, year,
                available ? "Available" : "Borrowed"
        ));
    }
}
