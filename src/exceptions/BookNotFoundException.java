package exceptions;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) {
        super(String.format("Покупатель с идентификатором %d не найден", id));
    }
}
