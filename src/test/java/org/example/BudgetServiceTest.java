package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;

public class BudgetServiceTest {
    private BudgetRepository repository;
    private BudgetService service;

    @BeforeEach
    public void setUp(){
        new File("test_budget.db").delete();
        DatabaseManager.setUrl("jdbc:sqlite:test_budget.db");
        DatabaseManager.initializeDatabase();
        repository = new BudgetRepository();
        service = new BudgetService(repository);
    }

    @Test
    public void shouldCalculateRemainingBudgetAccurately() {
        repository.addCategory(new BudgetCategory("Gaming",1500.0));
        repository.addTransaction(new Transaction("Gaming","Game",500.0,"EXPENSE","14-12-2026"));
        assertEquals(1000.0,service.getRemainingBudget("Gaming"),0.001);
    }
    @Test
    public void shouldFlagOverBudgetWhenSpendingExceedsLimit(){
        repository.addCategory(new BudgetCategory("Sport",2000.0));
        repository.addTransaction(new Transaction("Sport","Football",2500.0,"EXPENSE","14-12-2026"));
        assertTrue(service.isOverBudget("Sport"));
    }
    @Test
    public void shouldThrowExceptionWhenAmountIsNegative(){
        Transaction badTx = new Transaction("Groceries","Checkers",-100.0,"EXPENSE","14-12-2026");
        assertThrows(IllegalArgumentException.class,() -> service.recordTransaction(badTx));
    }
    @Test
    public void shouldThrowExceptionWhenTransactionTypeIsInvalid(){
        Transaction badTx = new Transaction("Groceries","Checkers",100.0,"REFUND","14-12-2026");
        assertThrows(IllegalArgumentException.class, () -> service.recordTransaction(badTx));
    }
    @Test
    public void shouldDeleteTransactionSuccessfully(){
        repository.addCategory(new BudgetCategory("Gaming",1500.0));
        repository.addTransaction(new Transaction("Gaming","Game",600.0,"EXPENSE","14-12-2026"));
        int id = repository.getAllTransactions().get(0).getId();
        service.deleteTransaction(id);
        assertTrue(repository.getAllTransactions().isEmpty());
    }
}
