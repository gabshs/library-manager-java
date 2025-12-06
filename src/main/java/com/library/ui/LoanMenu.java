package main.java.com.library.ui;

import main.java.com.library.model.Book;
import main.java.com.library.model.Client;
import main.java.com.library.model.Loan;
import main.java.com.library.service.BookService;
import main.java.com.library.service.ClientService;
import main.java.com.library.service.LoanService;
import main.java.com.library.utils.DateFormatter;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class LoanMenu {
    private final Scanner scanner;
    private final LoanService loanService;
    private final BookService bookService;
    private final ClientService clientService;

    public LoanMenu(LoanService loanService, BookService bookService, ClientService clientService, Scanner scanner) {
        this.loanService = loanService;
        this.bookService = bookService;
        this.clientService = clientService;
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
        System.out.println("\n--- Loan Menu ---");
        System.out.println("1. Create Loan");
        System.out.println("2. List Loans");
        System.out.println("3. View Loan");
        System.out.println("4. Update Loan");
        System.out.println("5. Delete Loan");
        System.out.println("6. List Loans by Client");
        System.out.println("0. Back to Main Menu");
        System.out.print("Select an option: ");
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
            case 1:
                createLoan();
                break;
            case 2:
                listAllLoans();
                break;
            case 3:
                viewLoan();
                break;
            case 4:
                updateLoan();
                break;
            case 5:
                deleteLoan();
                break;
            case 6:
                listLoansByClient();
                break;
            case 0:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    private void createLoan() {
        System.out.println("\n--- Create Loan ---");
        System.out.println("Select a book to loan:");
        Long bookId = selectAvailableBooks();

        Client client = selectOrCreateClient();
        if (client == null) {
            System.out.println("Client selection failed. Loan creation aborted.");
            return;
        }

        System.out.println("Enter return date (YYYY-MM-DD): ");
        String returnDateStr = scanner.nextLine();
        Date returnDate = DateFormatter.stringToDate(returnDateStr);

        Book book = bookService.findById(bookId);
        if (book == null || !book.isAvailable()) {
            System.out.println("Invalid book selection. Loan creation failed.");
            return;
        }

        loanService.save(new Loan(book, client, returnDate));
        System.out.println("Loan created successfully.");
    }

    private void listAllLoans() {
        System.out.println("\n--- All Loans ---");
        loanService.findAll().forEach(System.out::println);
    }

    private  void viewLoan() {
        System.out.println("\n--- View Loan ---");
        System.out.print("Enter Loan ID: ");
        Long loanId = Long.parseLong(scanner.nextLine());
        Loan loan = loanService.findById(loanId);

        if (loan == null) {
            System.out.println("Loan not found.");
            return;
        }

        System.out.println(loan);
    }

    private void updateLoan() {
        System.out.println("\n--- Update Loan ---");
        System.out.print("Enter Loan ID: ");
        Long loanId = Long.parseLong(scanner.nextLine());
        Loan loan = loanService.findById(loanId);

        if (loan == null) {
            System.out.println("Loan not found.");
            return;
        }

        Client client = selectOrCreateClient();
        if (client == null) {
            System.out.println("Client selection failed. Loan update aborted.");
            return;
        }

        try {
            loanService.save(new Loan(loan.getBook(), client, loan.getReturnDate()));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        System.out.print("Enter new return date (YYYY-MM-DD) (current: " + DateFormatter.dateToString(loan.getReturnDate()) + "): ");
        String returnDateStr = scanner.nextLine();
        Date returnDate = DateFormatter.stringToDate(returnDateStr);

        loan.setClient(client);
        loan.setReturnDate(returnDate);

        loanService.update(loan);
        System.out.println("Loan updated successfully.");
    }

    private void deleteLoan() {
        System.out.println("\n--- Delete Loan ---");
        System.out.print("Enter Loan ID: ");
        Long loanId = Long.parseLong(scanner.nextLine());

        boolean deleted = loanService.delete(loanId);
        if (deleted) {
            System.out.println("Loan deleted successfully.");
        } else {
            System.out.println("Loan not found. Deletion failed.");
        }
    }

    private void listLoansByClient() {
        System.out.println("\n--- List Loans by Client ---");
        Client client = selectExistingClient();
        if (client == null) {
            System.out.println("Client selection failed.");
            return;
        }

        List<Loan> loans = loanService.findByClientId(client.getId());
        if (loans.isEmpty()) {
            System.out.println("No loans found for this client.");
        } else {
            loans.forEach(System.out::println);
        }
    }

    private Long selectAvailableBooks() {
        System.out.println("\n--- Available Books ---");
        bookService.findAvailableBooks().forEach(System.out::println);

        System.out.print("\nEnter the ID of the book to loan: ");
        return Long.parseLong(scanner.nextLine());
    }

    private Client selectOrCreateClient() {
        System.out.println("\n--- Clients ---");
        System.out.println("1. Select Existing Client");
        System.out.println("2. Create New Client");
        System.out.print("Select an option: ");

        int option = readOption();

        switch (option) {
            case 1:
                return selectExistingClient();
            case 2:
                return createNewClient();
            default:
                System.out.println("Invalid option.");
                return null;
        }

    }

    private Client selectExistingClient() {
        System.out.println("\n--- Clients ---");
        List<Client> clients = clientService.findAll();

        if (clients.isEmpty()) {
            System.out.println("No clients available. Please create a new client first.");
            return null;
        }

        for (int i = 0; i < clients.size(); i++) {
            System.out.println((i + 1) + ". " + clients.get(i).getName());
        }

        System.out.print("\nSelect client number: ");
        int choice = readOption();

        if (choice < 1 || choice > clients.size()) {
            System.out.println("Invalid selection.");
            return null;
        }

        return clients.get(choice - 1);
    }

    private Client createNewClient() {
        System.out.println("\n--- Create New Client ---");
        System.out.print("Enter client name: ");
        String name = scanner.nextLine();
        System.out.print("Enter client email: ");
        String email = scanner.nextLine();

        Client client = new Client(name, email);
        clientService.save(client);
        System.out.println("Client created successfully.");
        return client;
    }
}
