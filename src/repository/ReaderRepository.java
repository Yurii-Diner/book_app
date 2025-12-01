package repository;

import domain.Reader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReaderRepository {
    private final Map<Long, Reader> database = new HashMap<>();
    private long maxId;

    public Reader save(Reader reader) {
        reader.setId(++maxId);
        database.put(maxId, reader);
        return reader;
    }

    public List<Reader> findAll() {
        // Как это работает:
        // 1. Метод values() возвращает нам коллекцию значений мапа (коллекцию покупателей).
        // 2. Эту коллекцию покупателей мы передаём в конструктор ArrayList.
        // 3. Создаётся ArrayList из тех же покупателей, которых вернул нам метод values().
        return new ArrayList<>(database.values());
    }

    public Reader findById(Long id) {
        return database.get(id);
    }

    public void update(Long id, String newName) {
        Reader reader = findById(id);
        if (reader != null) {
            reader.setName(newName);
        }
    }

    public void deleteById(Long id) {
        database.remove(id);
    }
}
