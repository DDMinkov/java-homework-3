package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Database.getInstance();

        ClientService clientService = new ClientService();

        System.out.println("--- Testing CRUD Operations ---");

        long newClientId = clientService.create("Nokia Corporation");
        System.out.println("Created client with ID: " + newClientId);

        String clientName = clientService.getById(newClientId);
        System.out.println("Fetched client name: " + clientName);

        clientService.setName(newClientId, "HMD Global");
        System.out.println("Updated client name to: " + clientService.getById(newClientId));

        List<Client> allClients = clientService.listAll();
        System.out.println("All clients in DB:");
        allClients.forEach(System.out.println);

        clientService.deleteById(newClientId);
        System.out.println("Client deleted successfully.");

        try {
            System.out.println("Trying to create client with too short name...");
            clientService.create("A"); 
        } catch (IllegalArgumentException e) {
            System.out.println("Validation caught expected error: " + e.getMessage());
        }
    }
}