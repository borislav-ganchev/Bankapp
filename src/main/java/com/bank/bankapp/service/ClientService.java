package com.bank.bankapp.service;

import com.bank.bankapp.entity.Client;
import com.bank.bankapp.entity.ClientType;
import com.bank.bankapp.repository.ClientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Client saveClient(Client client) {

        if (client.getType() == ClientType.INDIVIDUAL) {

            if (client.getFirstName() == null || client.getFirstName().isBlank() ||
                    client.getLastName() == null || client.getLastName().isBlank()) {
                throw new IllegalArgumentException("First and last name required for individuals");
            }

            if (client.getEgn() == null || client.getEgn().isBlank()) {
                throw new IllegalArgumentException("EGN is required for individuals");
            }

            // clear company fields
            client.setCompanyName(null);
            client.setOwnerFirstName(null);
            client.setOwnerLastName(null);
            client.setEik(null);
        }

        if (client.getType() == ClientType.COMPANY) {

            if (client.getCompanyName() == null || client.getCompanyName().isBlank()) {
                throw new IllegalArgumentException("Company name is required");
            }

            if (client.getOwnerFirstName() == null || client.getOwnerFirstName().isBlank() ||
                    client.getOwnerLastName() == null || client.getOwnerLastName().isBlank()) {
                throw new IllegalArgumentException("Owner name is required");
            }

            if (client.getEik() == null || client.getEik().isBlank()) {
                throw new IllegalArgumentException("EIK is required for companies");
            }

            // clear individual fields
            client.setFirstName(null);
            client.setLastName(null);
            client.setEgn(null);
        }

        return clientRepository.save(client);
    }

    public Client getClientById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
    }

    public Client getById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
    }
}