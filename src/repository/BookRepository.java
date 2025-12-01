package repository;

import domain.Book;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
Этот класс находится на втором слое нашего приложения - репозитории.
Задача репозитория - осуществлять доступ к данным, которые хранятся в базе данных.
В качестве имитации базы данных у нас здесь будет выступать Лист.

Репозиторий, как правило, реализует CRUD - функционал.
CRUD - Create, Read, Update, Delete
 */

public class BookRepository {

    // Имитация базы данных
    private final List<Book> database = new ArrayList<>();

    // Поле, которое учитывает, какой сейчас максимальный ID книги в базе данных
    private long maxId;

    // Метод, который сохраняет новую книку в базе данных (Create)
    public Book save(Book book) {
        book.setId(++maxId);
        database.add(book);
        return book;
    }

    // Метод, который возвращает все книги из базы данных (Read)
    public List<Book> findAll() {
        return database;
    }

    // Метод, который возвращает один книгу по идентификатору (Read)
    public Book findById(Long id) {
        for (Book book : database) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    // Метод, который изменяет цену продукта в базе данных (Update)
    public void update(Long id, double newPrice) {
        for (Book book : database) {
            if (book.getId().equals(id)) {
                book.setPrice(newPrice);
                break;
            }
        }
    }

    // Метод, который удаляет продукт из базы данных (Delete)
    public void deleteById(Long id) {
        Iterator<Book> iterator = database.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getId().equals(id)) {
                iterator.remove();
                break;
            }
        }
    }
}


