package controller;


import domain.Reader;
import service.ReaderService;

import java.util.List;

public class ReaderController {

    private final ReaderService service = new ReaderService();

    //    Сохранить читателя в базе данных (при сохранении читатель автоматически считается активным).
    public Reader save(String name) {
        Reader reader = new Reader(name);
        return service.save(reader);
    }

    //    Вернуть всех читателей из базы данных (активных).
    public List<Reader> getAll() {
        return service.getAllActiveReaders();
    }

    //    Вернуть одного читателя из базы данных по его идентификатору (если он активен).
    public Reader getById(Long id) {
        return service.getActiveReaderById(id);
    }

    //    Изменить одного читателя в базе данных по его идентификатору.
    public void update(Long id, String newName) {
        service.update(id, newName);
    }

    //    Удалить читателя из базы данных по его идентификатору.
    public void deleteById(Long id) {
        service.deleteById(id);
    }

    //    Удалить читателя из базы данных по его имени.
    public void deleteByName(String name) {
        service.deleteByName(name);
    }

    //    Восстановить удалённого читателя в базе данных по его идентификатору.
    public void restoreById(Long id) {
        service.restoreById(id);
    }

    //    Вернуть общее количество читателей в базе данных (активных).
    public int getCustomersNumber() {
        return service.getActiveReadersNumber();
    }

    //    Вернуть стоимость всех книг читателя по его идентификатору (если он активен).
    public double getReadersCartTotalCost(Long id) {
        return service.getReadersCartTotalCost(id);
    }

    //    Вернуть среднюю стоимость книги в списке читателя по идентификатору (если активна)
    public double getReadersCartAveragePrice(Long id) {
        return service.getReadersCartAveragePrice(id);
    }

    //    Добавить книгу в список читателя по их идентификаторам (если оба активны)
    public void addBookToReadersCart(Long customerId, Long productId) {
        service.addBookToReadersCart(customerId, productId);
    }

    //    Удалить книгу из списка читателя по их идентификаторам
    public void removeBookFromReadersCart(Long customerId, Long productId) {
        service.removeBookFromReadersCart(customerId, productId);
    }

    //    Полностью очистить список читателя по его идентификатору (если он активен)
    public void clearReadersCart(Long customerId) {
        service.clearReadersCart(customerId);
    }
}
