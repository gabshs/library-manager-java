package main.java.com.library.ui;

import main.java.com.library.model.Author;
import main.java.com.library.service.AuthorService;
import main.java.com.library.utils.DateFormatter;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class AuthorMenu {
    private final Scanner scanner;
    private final AuthorService authorService;

    public AuthorMenu(AuthorService authorService, Scanner scanner) {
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

    private void showMenu() {
        System.out.println("\n=== Author Menu ===");
        System.out.println("1. Add Author");
        System.out.println("2. View All Authors");
        System.out.println("3. Search Author by ID");
        System.out.println("4. Update Author");
        System.out.println("5. Delete Author");
        System.out.println("0. Return to Main Menu");
        System.out.print("Please select an option: ");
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
            case 1 -> addAuthor();
            case 2 -> listAllAuthors();
            case 3 -> findAuthorById();
            case 4 -> updateAuthor();
            case 5 -> deleteAuthor();
            case 0 -> System.out.println("Returning to Main Menu...");
            default -> System.out.println("Invalid option. Please try again.");
        }
    }

    private void addAuthor() {
        System.out.println("\n--- Add New Author ---");
        System.out.print("Enter author name: ");
        String name = scanner.nextLine();
        System.out.println("Enter author birth date (YYYY-MM-DD): ");
        String birthDateStr = scanner.nextLine();
        Date birthDate = DateFormatter.stringToDate(birthDateStr);
        if (birthDate == null) {
            System.out.println("Author not added due to invalid birth date.");
            return;
        }

        authorService.save(new Author(name, birthDate));
        System.out.println("Author added successfully.");
    }

    private void listAllAuthors() {
        System.out.println("\n--- List of All Authors ---");
        List<Author> authors = authorService.findAll();

        if (authors.isEmpty()) {
            System.out.println("No authors found.");
            return;
        }

        authors.forEach((System.out::println));
    }

    private void findAuthorById() {
        System.out.println("\n--- Search Author by ID ---");
        System.out.print("Enter author ID to search: ");
        Long id = Long.parseLong(scanner.nextLine());
        Author author = authorService.findById(id);

        if (author != null) {
            System.out.println("Author found: " + author);
        } else {
            System.out.println("Author with ID " + id + " not found.");
        }
    }

    private void updateAuthor() {
        System.out.println("\n--- Update Author ---");
        System.out.print("Enter author ID to update: ");
        Long id = Long.parseLong(scanner.nextLine());
        Author existingAuthor = authorService.findById(id);

        if (existingAuthor == null) {
            System.out.println("Author with ID " + id + " not found.");
            return;
        }

        System.out.print("Enter new author name (leave blank to keep current): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) {
            existingAuthor.setName(name);
        }

        System.out.print("Enter new birth date (YYYY-MM-DD) (leave blank to keep current): ");
        String birthDateStr = scanner.nextLine();
        if (!birthDateStr.trim().isEmpty()) {
            Date birthDate = DateFormatter.stringToDate(birthDateStr);
            if (birthDate != null) {
                existingAuthor.setBirthDate(birthDate);
            } else {
                System.out.println("Invalid date format. Birth date not updated.");
            }
        }

        authorService.update(existingAuthor);
        System.out.println("Author updated successfully.");
    }

    private void deleteAuthor() {
        System.out.println("\n--- Delete Author ---");
        System.out.print("Enter author ID to delete: ");
        Long id = Long.parseLong(scanner.nextLine());

        boolean deleted = authorService.delete(id);
        if (deleted) {
            System.out.println("Author deleted successfully.");
        } else {
            System.out.println("Author with ID " + id + " not found.");
        }
    }
}
