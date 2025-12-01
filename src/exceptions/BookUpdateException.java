package exceptions;

public class BookUpdateException extends RuntimeException {
    public BookUpdateException(String message) {
        super(message);
    }
}
