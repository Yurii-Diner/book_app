package exceptions;

public class ReaderNotFoundException extends RuntimeException {
    public ReaderNotFoundException(Long id) {
        super(String.format("Читатель с идентификатором %d не найден", id));
    }
}
