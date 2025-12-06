package main.java.com.library.repository;

import main.java.com.library.model.Author;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class AuthorRepository {
    private final Map<Long, Author> authors = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public void save(Author author) {
        if(author.getId() == null) {
            author.setId(idGenerator.getAndIncrement());
        }

        authors.put(author.getId(), author);
    }

    public List<Author> findAll() {
        return new ArrayList<>(authors.values());
    }

    public Author findById(Long id) {
        return authors.get(id);
    }

    public Author update(Author author) {
        if (author.getId() == null || !authors.containsKey(author.getId())) {
            return null;
        }

        authors.put(author.getId(), author);
        return author;
    }

    public boolean delete(Long id) {
        return authors.remove(id) != null;
    }
}
