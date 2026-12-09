import java.util.Scanner;
import library.catalog.*;
import library.exceptions.*;
import library.users.User;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        User user = new User("Student");

        // Add physical and digital media (Books, Journals, DVDs)
        lib.addItem(new Book("101", "Java Programming", "James Gosling", 2022, "Physical"));
        lib.addItem(new Book("102", "Python Basics", "John Smith", 2021, "Digital"));
        lib.addItem(new Book("103", "Data Structures", "Mark Allen", 2023, "Physical"));
        lib.addItem(new Journal("201", "Science Journal", 2024, "Digital"));
        lib.addItem(new DVD("301", "Java Tutorial", 2022, "Physical"));

        // Start background daemon thread for overdue notifications
        User.OverdueChecker checker = new User.OverdueChecker(lib);
        checker.start();

        int choice = -1;

        do {
            System.out.println("\n===== LIBRARY DIGITAL CATALOG & RESERVATION PORTAL =====");
            System.out.println("1. Display Catalog");
            System.out.println("2. Search by Title");
            System.out.println("3. Search by Author");
            System.out.println("4. Search by ISBN");
            System.out.println("5. Search by Year");
            System.out.println("6. Borrow Item");
            System.out.println("7. Return Item");
            System.out.println("8. View History");
            System.out.println("9. Borrowed Item Count");
            System.out.println("10. Add Book");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            Book book;
            Item item;

            switch (choice) {
                case 1:
                    lib.displayCatalog();
                    break;

                case 2:
                    System.out.print("Enter title: ");
                    book = lib.searchTitle(sc.nextLine());
                    if (book != null) {
                        book.display();
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter author: ");
                    book = lib.search(sc.nextLine());
                    if (book != null) {
                        book.display();
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter ISBN: ");
                    item = lib.search(sc.nextLine(), true);
                    if (item != null) {
                        item.display();
                    } else {
                        System.out.println("Item not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter publication year: ");
                    try {
                        int year = Integer.parseInt(sc.nextLine());
                        item = lib.search(year);
                        if (item != null) {
                            item.display();
                        } else {
                            System.out.println("Item not found!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid year!");
                    }
                    break;

                case 6:
                    System.out.print("Enter ISBN to borrow: ");
                    item = lib.search(sc.nextLine(), true);
                    if (item != null) {
                        try {
                            item.borrow(user);
                            System.out.println("Borrowed successfully!");
                            System.out.println("Due date: 7 days from today.");
                        } catch (BookAlreadyCheckedOutException | MaxLimitReachedException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    } else {
                        System.out.println("Item not found!");
                    }
                    break;

                case 7:
                    System.out.print("Enter ISBN to return: ");
                    item = lib.search(sc.nextLine(), true);
                    if (item != null) {
                        item.returnItem(user);
                    } else {
                        System.out.println("Item not found!");
                    }
                    break;

                case 8:
                    System.out.print("Enter ISBN: ");
                    item = lib.search(sc.nextLine(), true);
                    if (item != null) {
                        System.out.println(item.getHistory());
                    } else {
                        System.out.println("Item not found!");
                    }
                    break;

                case 9:
                    System.out.println("Borrowed items: " + user.getBorrowedCount() + " / " + User.LIMIT);
                    break;

                case 10:
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine().trim();
                    if (lib.search(isbn, true) != null) {
                        System.out.println("An item with ISBN " + isbn + " already exists!");
                        break;
                    }
                    System.out.print("Enter title: ");
                    String title = sc.nextLine().trim();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine().trim();
                    System.out.print("Enter publication year: ");
                    int addYear;
                    try {
                        addYear = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid year!");
                        break;
                    }
                    System.out.print("Enter media type (Physical/Digital): ");
                    String mediaType = sc.nextLine().trim();
                    if (!mediaType.equalsIgnoreCase("Physical") && !mediaType.equalsIgnoreCase("Digital")) {
                        System.out.println("Invalid media type! Must be Physical or Digital.");
                        break;
                    }
                    lib.addItem(new Book(isbn, title, author, addYear, mediaType));
                    System.out.println("Book added successfully!");
                    break;

                case 0:
                    System.out.println("Thank you for using the library!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        checker.interrupt();
        sc.close();
    }
}
