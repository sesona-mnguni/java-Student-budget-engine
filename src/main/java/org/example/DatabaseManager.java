package org.example;
import java.sql.*;

public class DatabaseManager {
    private static String url = "jdbc:sqlite:budget.db";

    public static Connection getConnection() throws SQLException{
        Connection conn = DriverManager.getConnection(url);
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
        }
        return conn;
    }

    public static void setUrl(String newUrl){
        url = newUrl;
    }

    public static void initializeDatabase() {
        String createCategoriesTable = """ 
        CREATE TABLE IF NOT EXISTS categories (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        name TEXT NOT NULL UNIQUE,
        monthly_limit REAL NOT NULL)""";

        String createTransactionsTable = """
        CREATE TABLE IF NOT EXISTS transactions (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        category_name TEXT NOT NULL,
        "description" TEXT NOT NULL,
        amount REAL NOT NULL,
        type TEXT NOT NULL,
        created_at TEXT NOT NULL,
        FOREIGN KEY (category_name) REFERENCES categories(name))""";

    try (Connection conn = getConnection();
    Statement stmt = conn.createStatement()){
        stmt.execute(createCategoriesTable);
        stmt.execute(createTransactionsTable);
        System.out.println("Database initialized successfully.");
    } catch (SQLException e) {
        System.err.println("Database initialization failed: " + e.getMessage());
    }
}
}
