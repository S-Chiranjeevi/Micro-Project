package library.catalog;

import java.time.LocalDate;
import library.exceptions.BookAlreadyCheckedOutException;
import library.exceptions.MaxLimitReachedException;
import library.users.User;

interface Borrowable {
    void borrow(User user) throws BookAlreadyCheckedOutException, MaxLimitReachedException;
    void returnItem(User user);
}

public abstract class Item implements Borrowable {

    protected String ISBN;
    protected String title;
    protected int year;
    protected String mediaType; // "Physical" or "Digital"
    protected Boolean available = true;
    protected StringBuffer history = new StringBuffer();

    protected LocalDate dueDate;
    protected User borrower;
    protected boolean notified = false;

    public Item(String ISBN, String title, int year, String mediaType) {
        this.ISBN = ISBN;
        this.title = title;
        this.year = year;
        this.mediaType = mediaType;
    }

    public String getISBN() { return ISBN; }
    public String getTitle() { return title; }
    public int getYear() { return year; }
    public String getMediaType() { return mediaType; }
    public Boolean isAvailable() { return available; }

    public abstract void display();

    // Borrow an item
    @Override
    public synchronized void borrow(User user)
            throws BookAlreadyCheckedOutException, MaxLimitReachedException {

        if (!available) {
            throw new BookAlreadyCheckedOutException();
        }

        user.addItem();

        available = false;
        borrower = user;
        dueDate = LocalDate.now().plusDays(7);
        notified = false;

        history.append("Borrowed by ")
               .append(user.getName())
               .append(" on ").append(LocalDate.now())
               .append("\n");
    }

    // Return an item
    @Override
    public synchronized void returnItem(User user) {
        if (available || borrower != user) {
            System.out.println("Invalid return!");
            return;
        }

        available = true;
        user.removeItem();

        history.append("Returned by ")
               .append(user.getName())
               .append(" on ").append(LocalDate.now())
               .append("\n");

        borrower = null;
        dueDate = null;
        notified = false;

        System.out.println("Item returned successfully!");
    }

    public synchronized String getHistory() {
        return history.toString();
    }

    // Check overdue items
    public synchronized void checkOverdue() {
        if (!available && !notified && dueDate != null && dueDate.isBefore(LocalDate.now())) {
            System.out.println("\nOVERDUE NOTIFICATION!");
            System.out.println("Item: " + title);
            System.out.println("Borrower: " + borrower.getName());
            notified = true;
        }
    }
}
