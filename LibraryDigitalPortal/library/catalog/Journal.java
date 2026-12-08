package library.catalog;

public class Journal extends Item {

    public Journal(String ISBN, String title, int year, String mediaType) {
        super(ISBN, title, year, mediaType);
    }

    @Override
    public void display() {
        System.out.println(String.format(
                "%-8s | %-8s | %-8s | %-20s | %-16s | %-6d | %-10s",
                "Journal", mediaType, ISBN, title, "-", year,
                available ? "Available" : "Borrowed"
        ));
    }
}
