package main.java.com.library.service;

import main.java.com.library.model.Client;
import main.java.com.library.repository.ClientRepository;

import java.util.List;

public class ClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public void save(Client client) {
        if (client.getName() == null || client.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Client name cannot be null or empty");
        }

        if (clientRepository.findById(client.getId()) != null) {
            throw new IllegalArgumentException("Client with ID " + client.getId() + " already exists");
        }

        if (client.getEmail() == null || !client.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }

        clientRepository.save(client);
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public Client findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid client ID");
        }

        return clientRepository.findById(id);
    }

    public void update(Client client) {
        if (client.getId() == null) {
            throw new IllegalArgumentException("Client ID cannot be null for update");
        }

        Client existingClient = clientRepository.findById(client.getId());
        if (existingClient == null) {
            throw new IllegalArgumentException("Client with ID " + client.getId() + " does not exist");
        }

        clientRepository.update(client);
    }

    public boolean delete(Long id) {
        Client client = findById(id);
        if (client == null) {
            return false;
        }

        return clientRepository.delete(id);
    }
}
