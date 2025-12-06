package main.java.com.library.ui;

import main.java.com.library.model.Author;
import main.java.com.library.model.Book;
import main.java.com.library.service.AuthorService;
import main.java.com.library.service.BookService;
import main.java.com.library.utils.DateFormatter;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class BookMenu {
    private final BookService bookService;
    private final AuthorService authorService;
    private final Scanner scanner;

    public BookMenu(BookService bookService, AuthorService authorService, Scanner scanner) {
        this.bookService = bookService;
        this.authorService = authorService;
        this.scanner = scanner;
    }

    public void display() {
        int option;
        do {
            showMenu();
            option = readOption();
            handleOption(option);
        } while (option != 0);
    }

    private int readOption() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void handleOption(int option) {
        switch (option) {
            case 1 -> registerBook();
            case 2 -> listAllBooks();
            case 3 -> listAvailableBooks();
            case 4 -> findBookById();
            case 5 -> updateBook();
            case 6 -> deleteBook();
            case 0 -> System.out.println("Returning to Main Menu...");
            default -> System.out.println("Invalid option. Please try again.");
        }
    }

    private void showMenu() {
        System.out.println("\n=== Book Menu ===");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. View available Books");
        System.out.println("4. Search Book by ID");
        System.out.println("5. Update Book");
        System.out.println("6. Delete Book");
        System.out.println("0. Return to Main Menu");
        System.out.print("Please select an option: ");
    }

    private void registerBook() {
        System.out.println("\n--- Register New Book ---");
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();

        Author author = selectOrCreateAuthor();
        if(author == null) {
            System.out.println("Book registration cancelled.");
            return;
        }

        try {
            bookService.save(new Book(title, author));
            System.out.println("Book added successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void listAllBooks() {
        System.out.println("\n--- All Books ---");
        List<Book> books = bookService.findAll();

        if(books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        books.forEach((System.out::println));
    }

    private void listAvailableBooks() {
        System.out.println("\n--- Available Books ---");
        List<Book> books = bookService.findAvailableBooks();

        if(books.isEmpty()) {
            System.out.println("No available books found.");
            return;
        }
        books.forEach((System.out::println));
    }

    private void findBookById() {
        System.out.println("\n--- Find Book by ID ---");
        System.out.print("Enter book ID: ");
        Long id = Long.parseLong(scanner.nextLine());

        try {
            Book book = bookService.findById(id);
            if(book != null) {
                System.out.println("\n" + book);
            } else {
                System.out.println("Book not found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void updateBook() {
        System.out.println("\n--- Update Book ---");
        System.out.print("Enter book ID to update: ");
        Long id = Long.parseLong(scanner.nextLine());

        try {
            Book existingBook = bookService.findById(id);
            if(existingBook == null) {
                System.out.println("Book not found.");
                return;
            }

            System.out.print("Enter new title (leave blank to keep current): ");
            String title = scanner.nextLine();


            if(!title.trim().isEmpty()) {
                existingBook.setTitle(title);
            }

            bookService.update(existingBook);
            System.out.println("Book updated successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void deleteBook() {
        System.out.println("\n--- Delete Book ---");
        System.out.print("Enter book ID to delete: ");
        Long id = Long.parseLong(scanner.nextLine());

        try {
            boolean deleted = bookService.delete(id);
            if(deleted) {
                System.out.println("Book deleted successfully.");
            } else {
                System.out.println("Book not found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private Author selectOrCreateAuthor() {
        System.out.println("\n--- Select Author ---");
        System.out.println("1. Select Existing Author");
        System.out.println("2. Create New Author");
        System.out.println("0. Cancel");
        System.out.print("Choose an option: ");

        int option = readOption();

        switch (option) {
            case 1 -> {
                return selectExistingAuthor();
            }
            case 2 -> {
                return createNewAuthor();
            }
            case 0 -> {
                return null;
            }
            default -> {
                System.out.println("Invalid option.");
                return null;
            }
        }
    }

    private Author selectExistingAuthor() {
        List<Author> authors = authorService.findAll();

        if (authors.isEmpty()) {
            System.out.println("No authors available. Please create a new author.");
            return null;
        }

        System.out.println("\n--- Existing Authors ---");
        for (int i = 0; i < authors.size(); i++) {
            System.out.println((i + 1) + ". " + authors.get(i).getName());
        }

        System.out.print("Select author number: ");
        int choice = readOption();

        if (choice < 1 || choice > authors.size()) {
            System.out.println("Invalid selection.");
            return null;
        }

        return authors.get(choice - 1);
    }

    private Author createNewAuthor() {
        System.out.println("\n--- Create New Author ---");
        System.out.print("Enter author name: ");
        String name = scanner.nextLine();
        System.out.println("Enter author birthdate (YYYY-MM-DD): ");
        String birthdateStr = scanner.nextLine();
        Date birthdate = DateFormatter.stringToDate(birthdateStr);


        try {
            Author author = new Author(name, birthdate);
            authorService.save(author);

            System.out.println("Author created successfully.");

            return author;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}
