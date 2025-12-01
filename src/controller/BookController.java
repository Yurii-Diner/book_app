package controller;


import domain.Book;
import service.BookService;

import java.util.List;

/*
Этот класс находится на четвёртом слое нашего приложения - контроллер.
Задача контроллера - принять запрос от внешней программы (клиента),
запросить необходимую операцию или данные у сервиса и отправить ответ клиенту.
 */
public class BookController {

    private final BookService service = BookService.getInstance();

    //Сохранить книгу в базе данных (при сохранении книга автоматически считается активной).
    public Book save(String title, double price) {
        Book book = new Book(title, price);
        return service.save(book);
    }

    //    Вернуть все книги из базы данных (активные).
    public List<Book> getAll() {
        return service.getAllActiveBooks();
    }

    //    Вернуть одну книгу из базы данных по ее идентификатору (если активна).
    public Book getById(Long id) {
        return service.getActiveBookById(id);
    }

    //    Изменить одну книгу в базе данных по ее идентификатору.
    public void update(Long id, double newPrice) {
        service.update(id, newPrice);
    }

    //    Удалить книгу из базы данных по ее идентификатору.
    public void deleteById(Long id) {
        service.deleteById(id);
    }

    //    Удалить книгу из базы данных по ее названию.
    public void deleteByTitle(String title) {
        service.deleteByTitle(title);
    }

    //    Восстановить удаленную книгу в базе данных по его идентификатору.
    public void restoreById(Long id) {
        service.restoreById(id);
    }

    //    Вернуть общее количество книг в базе данных (активных).
    public int getBooksNumber() {
        return service.getActiveBooksNumber();
    }

    //    Вернуть суммарную стоимость всех книг в базе данных (активных).
    public double getBooksTotalCost() {
        return service.getActiveBooksTotalCost();
    }

    //    Вернуть среднюю стоимость книги в базе данных (из активных).
    public double getBooksAveragePrice() {
        return service.getActiveBooksAveragePrice();
    }
}