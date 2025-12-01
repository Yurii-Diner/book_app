package exceptions;

public class BookSaveException extends RuntimeException {
    public BookSaveException(String message) {
        super(message);
    }
}
