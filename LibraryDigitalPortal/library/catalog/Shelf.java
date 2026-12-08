package library.catalog;

import java.util.ArrayList;
import java.util.Comparator;

public class Shelf<T extends Item> {

    private ArrayList<T> items = new ArrayList<>();

    public synchronized void addItem(T item) {
        items.add(item);
    }

    public synchronized ArrayList<T> getItems() {
        return new ArrayList<>(items);
    }

    public synchronized void sortItems() {
        items.sort(Comparator.comparing(Item::getTitle, String.CASE_INSENSITIVE_ORDER));
    }

    // Recursive binary search by title on sorted shelf
    public synchronized T binarySearchByTitle(String title, int low, int high) {
        if (low > high) {
            return null;
        }

        int mid = (low + high) / 2;
        T item = items.get(mid);
        int cmp = title.compareToIgnoreCase(item.getTitle());

        if (cmp == 0) {
            return item;
        }
        if (cmp < 0) {
            return binarySearchByTitle(title, low, mid - 1);
        }
        return binarySearchByTitle(title, mid + 1, high);
    }

    public synchronized void displayItems() {
        for (T item : items) {
            item.display();
        }
    }

    public synchronized int size() {
        return items.size();
    }
}
