package com.minalu.migration.service;

import com.minalu.migration.model.Client;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private final List<Client> legacyClients = new ArrayList<>();
    private final List<Client> newClients = new ArrayList<>();

    public ClientService() {
        legacyClients.add(new Client(1L, "Client A"));
        legacyClients.add(new Client(2L, "Client B"));
        legacyClients.add(new Client(3L, "Client C"));
    }

    public List<Client> getLegacyClients() {
        return legacyClients;
    }

    public List<Client> getNewClients() {
        return newClients;
    }

    public Client migrateClient(Long id) {
        Optional<Client> clientOpt = legacyClients.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        if (clientOpt.isEmpty()) {
            throw new IllegalArgumentException("Client not found");
        }

        Client client = clientOpt.get();

        if (client.isMigrated()) {
            throw new IllegalStateException("Client already migrated");
        }

        client.setMigrated(true);
        newClients.add(client);

        System.out.println("Migrated client " + id + " successfully");

        return client;
    }
}
