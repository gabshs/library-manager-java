package main.java.com.library.settings;

import main.java.com.library.repository.AuthorRepository;
import main.java.com.library.repository.BookRepository;
import main.java.com.library.repository.ClientRepository;
import main.java.com.library.repository.LoanRepository;
import main.java.com.library.service.AuthorService;
import main.java.com.library.service.BookService;
import main.java.com.library.service.ClientService;
import main.java.com.library.service.LoanService;

public class LibraryFactory {
    private static LibraryFactory instance;

    // Services
    private final BookService bookService;
    private final AuthorService authorService;
    private final LoanService loanService;
    private final ClientService clientService;

    private LibraryFactory() {
        // Repositories
        BookRepository bookRepository = new BookRepository();
        AuthorRepository authorRepository = new AuthorRepository();
        LoanRepository loanRepository = new LoanRepository();
        ClientRepository clientRepository = new ClientRepository();

        this.bookService = new BookService(bookRepository);
        this.authorService = new AuthorService(authorRepository);
        this.loanService = new LoanService(loanRepository, bookService);
        this.clientService = new ClientService(clientRepository);
    }

    public static LibraryFactory getInstance() {
        if (instance == null) {
            instance = new LibraryFactory();
        }
        return instance;
    }

    public BookService getBookService() {
        return bookService;
    }

    public AuthorService getAuthorService() {
        return authorService;
    }

    public LoanService getLoanService() {
        return loanService;
    }

    public ClientService getClientService() {
        return clientService;
    }
}
