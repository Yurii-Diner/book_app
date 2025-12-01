package service;
/*
Этот класс находится на третьем слое нашего приложения - слой сервисов.
Сервисы содержат всю бизнес-логику, то есть логику по всей необходимой
обработке объектов для целей нашего приложения.
Сервис не имеет прямого доступа к базе данных.
Чтобы работать с данными, сервис обращается к репозиторию.
 */

import domain.Book;
import exceptions.BookNotFoundException;
import exceptions.BookSaveException;
import exceptions.BookUpdateException;
import repository.BookRepository;

import java.util.List;

public class BookService {

    // Статическое поле, которое содержит объект этого же класса
    private static BookService instance;

    private final BookRepository repository = new BookRepository();

    // Приватным конструктором нельзя пользоваться за пределами класса
    private BookService() {
    }

    // Метод, который возвращает объект продуктового сервиса.
    // Если объект не был создан ранее, метод его создаёт.
    // Если объект уже создавался ранее, метод возвращает этот ранее созданный объект.
    // Этот паттерн называется Singleton.
    public static BookService getInstance() {
        if (instance == null) {
            instance = new BookService();
        }
        return instance;
    }

    //    Сохранить книгу в базе данных (при сохранении книга автоматически считается активной).
    public Book save(Book book) {
        if (book == null) {
            throw new BookSaveException("Книга не может быть null");
        }

        String title = book.getTitle();

        if (title == null || title.trim().isEmpty()) {
            throw new BookSaveException("Название книги не должно быть пустым");
        }

        if (book.getPrice() < 0) {
            throw new BookSaveException("Цена книги не должна быть отрицательной");
        }

        book.setActive(true);
        return repository.save(book);
    }

    //    Вернуть все книги из базы данных (активные).
    public List<Book> getAllActiveBooks() {
        return repository.findAll()
                .stream()
                .filter(Book::isActive)
                .toList();
    }

    //    Вернуть одну книгу из базы данных по его идентификатору (если активна).
    public Book getActiveBookById(Long id) {
        Book book = repository.findById(id);

        if (book == null || !book.isActive()) {
            throw new BookNotFoundException(id);
        }

        return book;
    }

    //    Изменить одну книгу в базе данных по ее идентификатору.
    public void update(Long id, double newPrice) {
        if (newPrice < 0) {
            throw new BookUpdateException("Цена продукта не должна быть отрицательной");
        }

        repository.update(id, newPrice);
    }

    //    Удалить книгк из базы данных по идентификатору.
    public void deleteById(Long id) {
        Book book = getActiveBookById(id);
        book.setActive(false);
    }

    //    Удалить книгу из базы данных по ее наименованию.
    public void deleteByTitle(String title) {
        getAllActiveBooks()
                .stream()
                .filter(x -> x.getTitle().equals(title))
                .forEach(x -> x.setActive(false));
    }

    //    Восстановить удалённую книгу в базе данных по его идентификатору.
    public void restoreById(Long id) {
        Book book = repository.findById(id);

        if (book == null) {
            throw new BookNotFoundException(id);
        }

        book.setActive(true);
    }

    //    Вернуть общее количество книг в базе данных (активных).
    public int getActiveBooksNumber() {
        return getAllActiveBooks().size();
    }

    //    Вернуть суммарную стоимость всех книг в базе данных (активных).
    public double getActiveBooksTotalCost() {

        return getAllActiveBooks()
                .stream()
                .mapToDouble(Book::getPrice)
                .sum();
    }

    //    Вернуть среднюю стоимость книги в базе данных (из активных).
    public double getActiveBooksAveragePrice() {

        return getAllActiveBooks()
                .stream()
                .mapToDouble(Book::getPrice)
                .average()
                .orElse(0.0);
    }
}


