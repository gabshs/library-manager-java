package main.java.com.library.model;

import main.java.com.library.utils.DateFormatter;

import java.util.Date;

public class Book {
    private Long id;
    private String title;
    private Author author;
    private boolean isAvailable;
    private final Date registeredAt;
    private Date updatedAt;

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        this.registeredAt = new Date();
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = new Date();
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
        this.updatedAt = new Date();
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
        this.updatedAt = new Date();
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isAvailable=" + isAvailable +
                ", registeredAt=" + DateFormatter.dateToString(registeredAt) +
                ", updatedAt=" + DateFormatter.dateToString(updatedAt) +
                '}';
    }
}
