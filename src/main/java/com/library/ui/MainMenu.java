package main.java.com.library.ui;

import main.java.com.library.settings.LibraryFactory;

import java.util.Scanner;

public class MainMenu {
    private final Scanner scanner;
    private final BookMenu bookMenu;
    private final AuthorMenu authorMenu;
    private final LoanMenu loanMenu;
    private final ClientMenu clientMenu;

    public MainMenu() {
        this.scanner = new Scanner(System.in);
        LibraryFactory factory = LibraryFactory.getInstance();

        this.bookMenu = new BookMenu(factory.getBookService(), factory.getAuthorService(), scanner);
        this.authorMenu = new AuthorMenu(factory.getAuthorService(), scanner);
        this.loanMenu = new LoanMenu(factory.getLoanService(), factory.getBookService(), factory.getClientService(), scanner);
        this.clientMenu = new ClientMenu(factory.getClientService(), scanner);
    }

    public void start() {
        int option;
        do {
            showMenu();
            option = readOption();
            handleOption(option);
        } while (option != 0);

        System.out.println("Exiting Library Management System. Goodbye!");
    }

    private void showMenu() {
        System.out.println("\n=== Library Management System ===");
        System.out.println("1. Book menu");
        System.out.println("2. Author menu");
        System.out.println("3. Loan menu");
        System.out.println("4. Client menu");
        System.out.println("0. Exit");
        System.out.print("Please select an option: ");
    }

    private int readOption() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Invalid option
        }
    }

    private void handleOption(int option) {
        switch (option) {
            case 1: bookMenu.display(); break;
            case 2: authorMenu.display(); break;
            case 3: loanMenu.display(); break;
            case 4: clientMenu.display(); break;
            case 0: break;
            default: System.out.println("Invalid option. Please try again."); break;
        }
    }
}
