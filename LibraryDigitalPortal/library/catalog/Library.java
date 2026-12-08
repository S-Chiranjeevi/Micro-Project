package library.catalog;

public class Library {

    private Shelf<Item> catalog = new Shelf<>();
    private Shelf<Book> books = new Shelf<>();

    public void addItem(Item item) {
        catalog.addItem(item);

        if (item instanceof Book) {
            books.addItem((Book) item);
            books.sortItems();
        }
    }

    // Recursive binary search by title in sorted book shelf
    public Book searchTitle(String title) {
        return books.binarySearchByTitle(title, 0, books.size() - 1);
    }

    // Overloaded search by author name
    public Book search(String author) {
        for (Book b : books.getItems()) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                return b;
            }
        }
        return null;
    }

    // Overloaded search by ISBN
    public Item search(String ISBN, boolean byISBN) {
        if (!byISBN) {
            return null;
        }
        for (Item item : catalog.getItems()) {
            if (item.getISBN().equalsIgnoreCase(ISBN)) {
                return item;
            }
        }
        return null;
    }

    // Overloaded search by publication year
    public Item search(int year) {
        for (Item item : catalog.getItems()) {
            if (item.getYear() == year) {
                return item;
            }
        }
        return null;
    }

    public void displayCatalog() {
        System.out.println("\n============================== LIBRARY CATALOG ==============================");
        System.out.println(String.format(
                "%-8s | %-8s | %-8s | %-20s | %-16s | %-6s | %-10s",
                "TYPE", "MEDIA", "ISBN", "TITLE", "AUTHOR", "YEAR", "STATUS"
        ));
        System.out.println("-----------------------------------------------------------------------------------------");
        catalog.displayItems();
    }

    public Shelf<Item> getCatalog() {
        return catalog;
    }
}
