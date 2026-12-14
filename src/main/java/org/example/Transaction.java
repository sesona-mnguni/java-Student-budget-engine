package org.example;

public class Transaction {
    private int id;
    private String categoryName;
    private String description;
    private double amount;
    private String type;
    private String createdAt;

    public Transaction(String categoryName, String description, double amount, String type, String createdAt) {
        this.categoryName = categoryName;
        this.description = description;
        this.amount = amount;
        this.type = type;
        this.createdAt = createdAt;

    }

    public Transaction(int id, String categoryName, String description, double amount, String type, String createdAt) {
        this.id = id;
        this.categoryName = categoryName;
        this.description = description;
        this.amount = amount;
        this.type = type;
        this.createdAt = createdAt;

    }

    public int getId() {
        return id;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
