package main.java.com.library.ui;

import main.java.com.library.model.Client;
import main.java.com.library.service.ClientService;

import java.util.List;
import java.util.Scanner;

public class ClientMenu {
    private final ClientService clientService;
    private final Scanner scanner;

    public ClientMenu(ClientService clientService, Scanner scanner) {
        this.clientService = clientService;
        this.scanner = scanner;
    }

    public void display() {
        int choice;
        do {
           showMenu();
           choice = readOption();
           handleOption(choice);
        } while (choice != 0);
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
            case 1 -> registerClient();
            case 2 -> listAllClients();
            case 3 -> findClientById();
            case 4 -> updateClient();
            case 5 -> deleteClient();
            case 0 -> System.out.println("Returning to Main Menu...");
            default -> System.out.println("Invalid option. Please try again.");
        }
    }

    private void showMenu() {
        System.out.println("\n=== Client Menu ===");
        System.out.println("1. Add Client");
        System.out.println("2. View All Clients");
        System.out.println("3. Search Client by ID");
        System.out.println("4. Update Client");
        System.out.println("5. Delete Client");
        System.out.println("0. Return to Main Menu");
        System.out.print("Please select an option: ");
    }

    private void registerClient() {
        System.out.println("\n--- Register New Client ---");
        System.out.println("Enter client name");
        String name = scanner.nextLine();

        System.out.println("Enter client email");
        String email = scanner.nextLine();

        clientService.save(new Client(name, email));
    }

    private  void listAllClients() {
        List<Client> clients = clientService.findAll();
        System.out.println("\n--- List of All Clients ---");

        if(clients.isEmpty()) {
            System.out.println("No clients found.");
            return;
        }

        clients.forEach((System.out::println));
    }

    private void findClientById() {
        System.out.println("\n--- Find Client by ID ---");
        System.out.print("Enter client ID: ");

        try {
            Long id = Long.parseLong(scanner.nextLine());
            Client client = clientService.findById(id);

            if(client != null) {
                System.out.println("Client found: " + client);
            } else {
                System.out.println("Client with ID " + id + " not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format. Please enter a numeric value.");
        }
    }

    private void updateClient() {
        System.out.println("\n--- Update Client ---");
        System.out.print("Enter client ID to update: ");

        try {
            Long id = Long.parseLong(scanner.nextLine());
            Client existingClient = clientService.findById(id);

            if(existingClient == null) {
                System.out.println("Client with ID " + id + " not found.");
                return;
            }

            System.out.print("Enter new name (current: " + existingClient.getName() + "): ");
            String name = scanner.nextLine();
            if(!name.trim().isEmpty()) {
                existingClient.setName(name);
            }

            System.out.print("Enter new email (current: " + existingClient.getEmail() + "): ");
            String email = scanner.nextLine();
            if(!email.trim().isEmpty()) {
                existingClient.setEmail(email);
            }

            clientService.update(existingClient);
            System.out.println("Client updated successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format. Please enter a numeric value.");
        }
    }

    private void deleteClient() {
        System.out.println("\n--- Delete Client ---");
        System.out.print("Enter client ID to delete: ");

        try {
            Long id = Long.parseLong(scanner.nextLine());
            boolean deleted = clientService.delete(id);

            if(deleted) {
                System.out.println("Client with ID " + id + " deleted successfully.");
            } else {
                System.out.println("Client with ID " + id + " not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format. Please enter a numeric value.");
        }
    }
}
