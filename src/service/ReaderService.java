package service;

import exceptions.ReaderNotFoundException;
import exceptions.ReaderSaveException;
import exceptions.ReaderUpdateException;
import repository.ReaderRepository;
import domain.Reader;
import domain.Book;

import java.util.Iterator;
import java.util.List;

public class ReaderService {

    private final ReaderRepository repository = new ReaderRepository();
    private final BookService bookService = BookService.getInstance();

    //    Сохранить читателя в базе данных (при сохранении читатель автоматически считается активным).
    public Reader save(Reader reader) {
        if (reader == null) {
            throw new ReaderSaveException("Читатель не может быть null");
        }

        String name = reader.getName();
        if (name == null || name.trim().isEmpty()) {
            throw new ReaderSaveException("Имя читателя не может быть пустым");
        }

        reader.setActive(true);

        return repository.save(reader);
    }

    //    Вернуть всех читателей из базы данных (активных).
    public List<Reader> getAllActiveReaders() {
        return repository.findAll()
                .stream()
                .filter(Reader::isActive)
                .toList();
    }

    //    Вернуть одного читателя из базы данных по его идентификатору (если он активен).
    public Reader getActiveReaderById(Long id) {
        Reader reader = repository.findById(id);

        if (reader == null || !reader.isActive()) {
            throw new ReaderNotFoundException(id);
        }
        return reader;
    }

    // Изменить одного читателя в базе данных по его идентификатору.
    public void update(Long id, String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            throw new ReaderUpdateException("Имя покупателя не может быть пустым");
        }
        repository.update(id, newName);
    }

    //    Удалить читателя из базы данных по его идентификатору.
    public void deleteById(Long id) {
        Reader reader = getActiveReaderById(id);
        reader.setActive(false);
    }

    //    Удалить читателя из базы данных по его имени.
    public void deleteByName(String name) {
        getAllActiveReaders()
                .stream()
                .filter(x -> x.getName().equals(name))
                .forEach(x -> x.setActive(false));
    }

    //    Восстановить удалённого читателя в базе данных по его идентификатору.
    public void restoreById(Long id) {
        Reader reader = repository.findById(id);

        if (reader == null) {
            throw new ReaderNotFoundException(id);
        }

        reader.setActive(true);
    }

    // Вернуть общее количество читателей в базе данных (активных).
    public int getActiveReadersNumber() {
        return getAllActiveReaders().size();
    }


    // Вернуть стоимость корзины покупателя по его идентификатору (если он активен).
    public double getReadersCartTotalCost(Long id) {
        return getActiveReaderById(id)
                .getCart()
                .stream()
                .filter(Book::isActive)
                .mapToDouble(Book::getPrice)
                .sum();
    }

    // Вернуть среднюю стоимость книги в корзине покупателя по его идентификатору (если он активен)
    public double getReadersCartAveragePrice(Long id) {
        return getActiveReaderById(id)
                .getCart()
                .stream()
                .filter(Book::isActive)
                .mapToDouble(Book::getPrice)
                .average()
                .orElse(0.0);
    }

    //    Добавить товар в корзину покупателя по их идентификаторам (если оба активны)
    public void addBookToReadersCart(Long customerId, Long bookId) {
        Reader reader = getActiveReaderById(customerId);
        Book book = bookService.getActiveBookById(bookId);
        reader.getCart().add(book);
    }

    // Удалить книгу из корзины покупателя по ее идентификатору
    public void removeBookFromReadersCart(Long readerId, Long bookId) {

        // Удаление только одной книги
        Reader reader = getActiveReaderById(readerId);
        List<Book> cart = reader.getCart();
        Iterator<Book> iterator = cart.iterator();

        while (iterator.hasNext()) {
            if (iterator.next().getId().equals(bookId)) {
                iterator.remove();
                break;
            }
        }
    }

    // Полностью очистить корзину покупателя по его идентификатору (если он активен)
    public void clearReadersCart(Long id) {
        Reader reader = getActiveReaderById(id);
        reader.getCart().clear();
    }
}

