package main.java.com.library.repository;

import main.java.com.library.model.Client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class ClientRepository {
    private final Map<Long, Client> clients = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public void save(Client client) {
        if(client.getId() == null) {
            client.setId(idGenerator.getAndIncrement());
        }

        clients.put(client.getId(), client);
    }

    public Client findById(Long id) {
        return clients.get(id);
    }

    public List<Client> findAll() {
        return new ArrayList<>(clients.values());
    }

    public Client update(Client client) {
        if (client.getId() == null || !clients.containsKey(client.getId())) {
            return null;
        }

        clients.put(client.getId(), client);
        return client;
    }

    public boolean delete(Long id) {
        return clients.remove(id) != null;
    }
}
