package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientService {

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Client name cannot be null or empty.");
        }
        if (name.length() < 2 || name.length() > 50) {
            throw new IllegalArgumentException("Client name length must be between 2 and 50 characters. Given: " + name.length());
        }
    }

    public long create(String name) {
        validateName(name);
        String sql = "INSERT INTO client (name) VALUES (?)";

        try (Connection conn = Database.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, name);
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getLong(1);
                } else {
                    throw new SQLException("Creating client failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error occurred while creating client", e);
        }
    }

    public String getById(long id) {
        String sql = "SELECT name FROM client WHERE id = ?";

        try (Connection conn = Database.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("name");
                } else {
                    throw new IllegalArgumentException("Client with ID " + id + " not found.");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error occurred while fetching client", e);
        }
    }

    public void setName(long id, String name) {
        validateName(name);
        String sql = "UPDATE client SET name = ? WHERE id = ?";

        try (Connection conn = Database.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, name);
            stmt.setLong(2, id);
            
            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated == 0) {
                throw new IllegalArgumentException("Client with ID " + id + " does not exist. Update failed.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error occurred while updating client name", e);
        }
    }

    public void deleteById(long id) {
        String sql = "DELETE FROM client WHERE id = ?";

        try (Connection conn = Database.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            int rowsDeleted = stmt.executeUpdate();
            if (rowsDeleted == 0) {
                throw new IllegalArgumentException("Client with ID " + id + " does not exist. Delete failed.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error occurred while deleting client", e);
        }
    }

    // READ (All)
    public List<Client> listAll() {
        String sql = "SELECT id, name FROM client";
        List<Client> clients = new ArrayList<>();

        try (Connection conn = Database.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                clients.add(new Client(rs.getLong("id"), rs.getString("name")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error occurred while fetching all clients", e);
        }
        return clients;
    }
}