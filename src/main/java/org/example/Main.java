package org.example;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        DatabaseManager.initializeDatabase();
        BudgetRepository repository = new BudgetRepository();
        BudgetService service = new BudgetService(repository);
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\n=== Student Budget Engine ===");
            System.out.println("1. Add Category");
            System.out.println("2. Record Transaction");
            System.out.println("3. View Category Summary");
            System.out.println("4. List All Transactions");
            System.out.println("5. Delete Transaction");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Category name: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Monthly limit: ");
                        double limit = Double.parseDouble(scanner.nextLine().trim());
                        repository.addCategory(new BudgetCategory(name, limit));
                        System.out.println("Category saved!");
                    }
                    case "2" -> {
                        System.out.print("Category Name: ");
                        String catName = scanner.nextLine().trim();
                        System.out.print("description: ");
                        String desc = scanner.nextLine().trim();
                        System.out.print("Amount: ");
                        double amount = Double.parseDouble(scanner.nextLine().trim());
                        System.out.print("INCOME or EXPENSE: ");
                        String type = scanner.nextLine().trim();
                        System.out.print("Date: ");
                        String date = scanner.nextLine().trim();
                        service.recordTransaction(new Transaction(catName,desc,amount,type,date));
                    }

                    case "3" -> {
                        System.out.print("Category name: ");
                        String catName = scanner.nextLine().trim();
                        System.out.println("Total spent: R" + service.getTotalSpentForCategory(catName));
                        System.out.println("Remaining budget: R" + service.getRemainingBudget(catName));
                        System.out.println("Overbudget: " + service.isOverBudget(catName));
                    }
                    case "4" -> {
                        for(Transaction t : repository.getAllTransactions()){
                            System.out.println(t);
                        }
                    }
                    case "5" -> {
                        System.out.print("Id: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        service.deleteTransaction(id);
                        System.out.println("The transaction has been deleted.");
                    }
                    case "6" -> {
                        running = false;
                        System.out.println("Goodbye!");
                    }
                    default -> System.out.println("Invalid option. Please enter 1-6.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid number format. Please try again.");
            } catch (IllegalArgumentException e) {
                System.err.println("Validation error: " + e.getMessage());
            }
        }
        scanner.close();


    }
}