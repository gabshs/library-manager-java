package main.java.com.library.service;

import main.java.com.library.model.Author;
import main.java.com.library.repository.AuthorRepository;

import java.util.List;

public class AuthorService {
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public void save(Author author) {
        if(author.getName() == null || author.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Author name cannot be null or empty");
        }

        Author existingAuthor = authorRepository.findById(author.getId());
        if(existingAuthor != null) {
            throw new IllegalArgumentException("Author with ID " + author.getId() + " already exists");
        }

        authorRepository.save(author);
    }

    public Author findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid author ID");
        }

        return authorRepository.findById(id);
    }

    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    public Author update(Author author) {
        if(author.getId() == null) {
            throw new IllegalArgumentException("Author ID cannot be null for update");
        }

        Author existingAuthor = authorRepository.findById(author.getId());
        if(existingAuthor == null) {
            throw new IllegalArgumentException("Author with ID " + author.getId() + " does not exist");
        }

        return authorRepository.update(author);
    }

    public boolean delete(Long id) {
        Author author = findById(id);
        if(author == null) {
            return false;
        }

        return authorRepository.delete(id);
    }
}
