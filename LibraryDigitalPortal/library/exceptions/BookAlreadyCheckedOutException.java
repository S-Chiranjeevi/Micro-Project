package library.exceptions;

/**
 * Thrown when a user tries to borrow an item that is already checked out.
 */
public class BookAlreadyCheckedOutException extends Exception {

    public BookAlreadyCheckedOutException() {
        super("This item is already checked out.");
    }

    public BookAlreadyCheckedOutException(String message) {
        super(message);
    }
}
