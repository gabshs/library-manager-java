package main.java.com.library.service;

import main.java.com.library.model.Book;
import main.java.com.library.repository.BookRepository;

import java.util.List;

public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void save(Book book) {
        if(book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be null or empty");
        }

        Book existingBook = bookRepository.findById(book.getId());
        if(existingBook != null) {
            throw new IllegalArgumentException("Book with ID " + book.getId() + " already exists");
        }

        bookRepository.save(book);
    }

    public Book findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid book ID");
        }

        return bookRepository.findById(id);
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public List<Book> findAvailableBooks() {
        return bookRepository.findAvailableBooks();
    }

    public void update(Book book) {
        if(book.getId() == null) {
            throw new IllegalArgumentException("Book ID cannot be null for update");
        }

        Book existingBook = bookRepository.findById(book.getId());
        if(existingBook == null) {
            throw new IllegalArgumentException("Book with ID " + book.getId() + " does not exist");
        }

        bookRepository.update(book);
    }

    public boolean delete(Long id) {
        Book book = findById(id);
        if(book == null) {
            return false;
        }

        if(!book.isAvailable()) {
            throw new IllegalStateException("Cannot delete a book that is currently checked out");
        }

        return bookRepository.delete(id);
    }

    public void markAsUnavailable(Long id) {
        Book book = findById(id);
        if(book == null) {
            throw new IllegalArgumentException("Book with ID " + id + " does not exist");
        }

        if(!book.isAvailable()) {
            throw new IllegalStateException("Book with ID " + id + " is already marked as unavailable");
        }

        book.setIsAvailable(false);
        bookRepository.update(book);
    }

    public void markAsAvailable(Long id) {
        Book book = findById(id);
        if (book == null) {
            throw new IllegalArgumentException("Book with ID " + id + " does not exist");
        }
        if (book.isAvailable()) {
            throw new IllegalStateException("Book with ID " + id + " is already marked as available");
        }
        book.setIsAvailable(true);
        bookRepository.update(book);
    }
}
