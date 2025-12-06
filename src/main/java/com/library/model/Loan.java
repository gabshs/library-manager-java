package main.java.com.library.model;

import main.java.com.library.utils.DateFormatter;

import java.util.Date;

public class Loan {
    private Long id;
    private Book book;
    private Client client;
    private final Date loanDate;
    private Date returnDate;

    public Loan(Book book, Client client, Date returnDate) {
        this.book = book;
        this.client = client;
        this.loanDate = new Date();
        this.returnDate = returnDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Date getLoanDate() {
        return loanDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id=" + id +
                ", book=" + book +
                ", client=" + client +
                ", loanDate=" + DateFormatter.dateToString(loanDate) +
                ", returnDate=" + DateFormatter.dateToString(returnDate) +
                '}';
    }
}
