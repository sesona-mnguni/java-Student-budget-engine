package org.example;

public class BudgetCategory {
    private int id;
    private String name;
    private double monthlyLimit;

    public BudgetCategory(String name, double monthlyLimit){
        this.name = name;
        this.monthlyLimit = monthlyLimit;
    }
    public BudgetCategory(int id, String name, double monthlyLimit){
        this.id = id;
        this.name = name;
        this.monthlyLimit = monthlyLimit;
    }

    public int getId() {
        return id;
    }

    public String getName(){
        return name;
    }
    public double getMonthlyLimit() {
        return monthlyLimit;
    }
}
