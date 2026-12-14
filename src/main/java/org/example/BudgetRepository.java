package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BudgetRepository {
    // 1. WRITE OPERATION (INSERT): Uses executeUpdate() and ? placeholders
    public void addCategory(BudgetCategory category) {
        String sql = "INSERT INTO categories (name, monthly_limit) VALUES (?, ?);";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Fill the ? placeholders by position (1-indexed, NOT 0-indexed!)
            pstmt.setString(1, category.getName());
            pstmt.setDouble(2, category.getMonthlyLimit());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding category: " + e.getMessage());
        }
    }

    // 2. READ OPERATION (SELECT): Uses executeQuery() and ResultSet
    public List<BudgetCategory> getAllCategories() {
        List<BudgetCategory> categories = new ArrayList<>();
        String sql = "SELECT id, name, monthly_limit FROM categories;";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            // rs.next() moves the cursor down one row at a time until no rows remain
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double monthlyLimit = rs.getDouble("monthly_limit");

                categories.add(new BudgetCategory(id, name, monthlyLimit));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching categories: " + e.getMessage());
        }

        return categories;
    }

    public void addTransaction(Transaction transaction) {
        String sql = "INSERT INTO transactions (category_name, description, amount, type, created_at) VALUES (?,?,?,?,?);";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, transaction.getCategoryName());
            pstmt.setString(2, transaction.getDescription());
            pstmt.setDouble(3, transaction.getAmount());
            pstmt.setString(4, transaction.getType());
            pstmt.setString(5, transaction.getCreatedAt());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding transcations: " + e.getMessage());
        }
    }

    public List<Transaction> getAllTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        String sql = " SELECT id,category_name,description,amount,type,created_at FROM transactions; ";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String categoryName = rs.getString("category_name");
                String description = rs.getString("description");
                double amount = rs.getDouble("amount");
                String type = rs.getString("type");
                String createdAt = rs.getString("created_at");

                transactions.add(new Transaction(id, categoryName, description, amount, type, createdAt));
            }
        } catch (SQLException e) {
            System.err.print("Error getting transactions: " + e.getMessage());
        }
        return transactions;
    }

    public List<Transaction> getTransactionsByCategory(String categoryName) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT id,category_name,description,amount,type,created_at FROM transactions WHERE category_name = ?;";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, categoryName);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String catName = rs.getString("category_name");
                    String description = rs.getString("description");
                    double amount = rs.getDouble("amount");
                    String type = rs.getString("type");
                    String createdAt = rs.getString("created_at");

                    transactions.add(new Transaction(id, catName, description, amount, type, createdAt));
                }
            }
        } catch (SQLException e) {
            System.err.print("Error getting transactions by category: " + e.getMessage());
        }
        return transactions;
    }

    public void deleteTransaction(int id){
        String sql = "DELETE FROM transactions WHERE id = ?;";

        try(Connection conn = DatabaseManager.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setInt(1,id);
            pstmt.executeUpdate();
        }catch(SQLException e){
            System.err.print("There was an error deleting transaction: " + e.getMessage());
        }
    }

}
