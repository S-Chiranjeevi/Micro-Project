package library.users;

import library.catalog.Item;
import library.catalog.Library;
import library.exceptions.MaxLimitReachedException;

public class User {

    private String name;
    private int borrowedCount = 0;
    public static final int LIMIT = 3;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public synchronized void addItem() throws MaxLimitReachedException {
        if (borrowedCount >= LIMIT) {
            throw new MaxLimitReachedException();
        }
        borrowedCount++;
    }

    public synchronized void removeItem() {
        if (borrowedCount > 0) {
            borrowedCount--;
        }
    }

    public synchronized int getBorrowedCount() {
        return borrowedCount;
    }

    // Background daemon thread scanning for overdue items
    public static class OverdueChecker extends Thread {

        private Library library;

        public OverdueChecker(Library library) {
            this.library = library;
            setDaemon(true);
        }

        @Override
        public void run() {
            while (!isInterrupted()) {
                for (Item item : library.getCatalog().getItems()) {
                    item.checkOverdue();
                }

                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    interrupt();
                }
            }
        }
    }
}
