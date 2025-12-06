package main.java.com.library.service;

import main.java.com.library.model.Book;
import main.java.com.library.model.Loan;
import main.java.com.library.repository.LoanRepository;

import java.util.Date;
import java.util.List;

public class LoanService {
    private final LoanRepository loanRepository;
    private final BookService bookService;

    public LoanService(LoanRepository loanRepository, BookService bookService) {
        this.loanRepository = loanRepository;
        this.bookService = bookService;
    }

    public void save(Loan loan) {
        if (loan == null || loan.getBook() == null || loan.getClient() == null)  {
            throw new IllegalArgumentException("Loan book, loan cannot be null");
        }
        Book book = bookService.findById(loan.getBook().getId());

        if (!book.isAvailable()) {
            throw new IllegalStateException("Book is not available for loan");
        }

        if(loan.getReturnDate() != null && loan.getLoanDate().after(loan.getReturnDate())) {
            throw new IllegalArgumentException("Return date cannot be before loan date");
        }
        bookService.markAsUnavailable(loan.getBook().getId());
        loanRepository.save(loan);
    }

    public Loan findById(Long id) {
        return loanRepository.findById(id);
    }

    public List<Loan> findByClientId(Long clientId) {
        return loanRepository.findByClientId(clientId);
    }

    public List<Loan> findAll() {
        return loanRepository.findAll();
    }

    public Loan update(Loan loan) {
        if (loan == null || loan.getId() == null) {
            throw new IllegalArgumentException("Loan or Loan ID cannot be null for update");
        }

        Loan doesLoanExist = loanRepository.findById(loan.getId());
        if (doesLoanExist == null) {
            throw new IllegalArgumentException("Loan with ID " + loan.getId() + " does not exist");
        }
        return loanRepository.update(loan);
    }

    public void returnLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId);
        if (loan == null) {
            throw new IllegalArgumentException("Loan not found");
        }

        if (loan.getReturnDate() != null) {
            throw new IllegalStateException("Loan already returned");
        }

        loan.setReturnDate(new Date());
        loanRepository.update(loan);
        bookService.markAsAvailable(loan.getBook().getId());
    }

    public boolean delete(Long id) {
        Loan loan = loanRepository.delete(id);
        if (loan != null) {
            bookService.markAsAvailable(loan.getBook().getId());
            return true;
        }
        return false;
    }
}
