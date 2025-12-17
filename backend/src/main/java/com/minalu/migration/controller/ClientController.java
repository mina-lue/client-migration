package com.minalu.migration.controller;

import com.minalu.migration.model.Client;
import com.minalu.migration.service.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/legacy/clients")
    public List<Client> getLegacyClients() {
        return clientService.getLegacyClients();
    }

    @GetMapping("/new/clients")
    public List<Client> getNewClients() {
        return clientService.getNewClients();
    }

    @PostMapping("/migrate/{id}")
    public ResponseEntity<?> migrateClient(@PathVariable Long id) {
        try {
            Client migratedClient = clientService.migrateClient(id);
            return ResponseEntity.ok(migratedClient);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}