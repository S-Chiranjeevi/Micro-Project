package library.exceptions;

/**
 * Thrown when a user reaches the maximum allowed borrowing limit.
 */
public class MaxLimitReachedException extends Exception {

    public MaxLimitReachedException() {
        super("Maximum borrowing limit reached.");
    }

    public MaxLimitReachedException(String message) {
        super(message);
    }
}
