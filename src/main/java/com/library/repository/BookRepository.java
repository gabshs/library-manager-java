package main.java.com.library.repository;

import main.java.com.library.model.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class BookRepository {
    private final Map<Long, Book> books = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public void save(Book book) {
        if(book.getId() == null) {
            book.setId(idGenerator.getAndIncrement());
        }

        books.put(book.getId(), book);
    }

    public Book findById(Long id) {
        return books.get(id);
    }

    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    public Book update(Book book) {
        if (book.getId() == null || !books.containsKey(book.getId())) {
            return null;
        }

        books.put(book.getId(), book);
        return book;
    }

    public boolean delete(Long id) {
        return books.remove(id) != null;
    }

    public List<Book> findAvailableBooks() {
        return books.values().stream()
                .filter(Book::isAvailable)
                .toList();
    }
}
