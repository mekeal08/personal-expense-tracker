import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Main class for the Personal Expense Tracker.
 *
 * @author Mehmet
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Expense> expenses = loadExpenses();

        boolean running = true;

        while (running) {
            System.out.println("\n===== PERSONAL EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Total Spending");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    System.out.print("Enter expense name: ");
                    String name = scanner.nextLine().trim();

                    if (name.isEmpty() || name.contains("|")) {
                        System.out.println("Invalid name. Please enter a valid name without |.");
                        break;
                    }

                    System.out.print("Enter expense amount: ");
                    String amountInput = scanner.nextLine();

                    double amount;

                    try {
                        amount = Double.parseDouble(amountInput);

                        if (amount <= 0 || !Double.isFinite(amount)) {
                            System.out.println("Amount must be a positive number.");
                            break;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Please enter a number.");
                        break;
                    }

                    System.out.print("Enter expense category: ");
                    String category = scanner.nextLine().trim();

                    if (category.isEmpty() || category.contains("|")) {
                        System.out.println("Invalid category. Please enter a valid category without |.");
                        break;
                    }

                    Expense expense = new Expense(name, amount, category);
                    expenses.add(expense);

                    System.out.println("Expense added successfully!");
                    break;

                case "2":
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses recorded yet.");
                    } else {
                        System.out.println("\n===== ALL EXPENSES =====");

                        for (Expense e : expenses) {
                            System.out.println("Name: " + e.getName());
                            System.out.printf("Amount: $%.2f%n", e.getAmount());
                            System.out.println("Category: " + e.getCategory());
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                case "3":
                    double total = 0;

                    for (Expense e : expenses) {
                        total += e.getAmount();
                    }

                    System.out.printf("Total Spending: $%.2f%n", total);
                    break;

                case "4":
                    saveExpenses(expenses);
                    running = false;
                    System.out.println("Thank you for using Personal Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1-4.");
            }
        }

        scanner.close();
    }

    /**
     * Loads previously saved expenses from a text file.
     *
     * @return the list of loaded expenses
     */
    public static ArrayList<Expense> loadExpenses() {
        ArrayList<Expense> expenses = new ArrayList<>();
        File file = new File("expenses.txt");

        if (file.exists()) {
            try {
                Scanner fileScanner = new Scanner(file);

                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    String[] parts = line.split("\\|", 3);

                    if (parts.length == 3) {
                        try {
                            String name = parts[0];
                            double amount = Double.parseDouble(parts[1]);
                            String category = parts[2];

                            if (!name.isEmpty() && !category.isEmpty()
                                    && amount > 0 && Double.isFinite(amount)) {
                                expenses.add(new Expense(name, amount, category));
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Skipping invalid expense record.");
                        }
                    }
                }

                fileScanner.close();

            } catch (IOException e) {
                System.out.println("Error loading expenses: " + e.getMessage());
            }
        }

        return expenses;
    }

    /**
     * Saves all expenses to a text file.
     *
     * @param expenses the list of expenses to save
     */
    public static void saveExpenses(ArrayList<Expense> expenses) {
        try {
            FileWriter writer = new FileWriter("expenses.txt");

            for (Expense e : expenses) {
                writer.write(e.getName() + "|"
                        + e.getAmount() + "|"
                        + e.getCategory()
                        + System.lineSeparator());
            }

            writer.close();
            System.out.println("Expenses saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }
}
