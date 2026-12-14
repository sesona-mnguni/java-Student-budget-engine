package org.example;
import java.util.List;

public class BudgetService {
    private final BudgetRepository repository;

    public BudgetService(BudgetRepository repository) {
        this.repository = repository;
    }

    // Worked Reference: Sums all EXPENSE transactions for a given category
    public double getTotalSpentForCategory(String categoryName) {
        List<Transaction> transactions = repository.getTransactionsByCategory(categoryName);
        double total = 0.0;

        for (Transaction t : transactions) {
            if ("EXPENSE".equalsIgnoreCase(t.getType())) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public void recordTransaction(Transaction transaction){
        if (transaction.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        else if(!"EXPENSE".equalsIgnoreCase(transaction.getType()) && !"INCOME".equalsIgnoreCase(transaction.getType())){
            throw new IllegalArgumentException("Type must be EXPENSE or INCOME.");
        }
        repository.addTransaction(transaction);
    }

    public double getRemainingBudget(String categoryName){
        for(BudgetCategory category : repository.getAllCategories()) {
            if (categoryName.equalsIgnoreCase(category.getName())) {
                return category.getMonthlyLimit() - getTotalSpentForCategory(categoryName);
            }
        }
        throw new IllegalArgumentException("Category not found: " + categoryName);

    }

    public boolean isOverBudget(String categoryName){
        return getRemainingBudget(categoryName) < 0;
    }

    public void deleteTransaction(int id){
        if (id <= 0) throw new IllegalArgumentException("An id number cant be less than zero.");
        repository.deleteTransaction(id);
    }
}

