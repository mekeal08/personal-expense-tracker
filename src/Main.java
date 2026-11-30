import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;

/**
 * Main class for the Personal Expense Tracker.
 *
 * @author Mehmet
 * @version 2.0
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
            System.out.println("4. Edit Expense");
            System.out.println("5. Delete Expense");
            System.out.println("6. View Monthly Summary");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addExpense(scanner, expenses);
                    break;
                case "2":
                    viewExpenses(expenses);
                    break;
                case "3":
                    viewTotal(expenses);
                    break;
                case "4":
                    editExpense(scanner, expenses);
                    break;
                case "5":
                    deleteExpense(scanner, expenses);
                    break;
                case "6":
                    monthlySummary(scanner, expenses);
                    break;
                case "7":
                    saveExpenses(expenses);
                    running = false;
                    System.out.println("Thank you for using Personal Expense Tracker!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-7.");
            }
        }

        scanner.close();
    }

    public static void addExpense(Scanner scanner, ArrayList<Expense> expenses) {
        System.out.print("Enter expense name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty() || name.contains("|")) {
            System.out.println("Invalid expense name.");
            return;
        }

        System.out.print("Enter expense amount: ");
        double amount;

        try {
            amount = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return;
        }

        if (amount <= 0 || !Double.isFinite(amount)) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        System.out.print("Enter expense category: ");
        String category = scanner.nextLine().trim();

        if (category.isEmpty() || category.contains("|")) {
            System.out.println("Invalid category.");
            return;
        }

        Expense expense = new Expense(name, amount, category, LocalDate.now());
        expenses.add(expense);

        System.out.println("Expense added successfully!");
    }

    public static void viewExpenses(ArrayList<Expense> expenses) {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        System.out.println("\n===== ALL EXPENSES =====");

        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);

            System.out.println("Expense #" + (i + 1));
            System.out.println("Name: " + e.getName());
            System.out.printf("Amount: $%.2f%n", e.getAmount());
            System.out.println("Category: " + e.getCategory());
            System.out.println("Date: " + e.getDate());
            System.out.println("-------------------------");
        }
    }

    public static void viewTotal(ArrayList<Expense> expenses) {
        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        System.out.printf("Total Spending: $%.2f%n", total);
    }

    public static void editExpense(Scanner scanner, ArrayList<Expense> expenses) {
        if (expenses.isEmpty()) {
            System.out.println("There are no expenses to edit.");
            return;
        }

        viewExpenses(expenses);
        System.out.print("Enter the expense number to edit: ");

        int number;

        try {
            number = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return;
        }

        if (number < 1 || number > expenses.size()) {
            System.out.println("Invalid expense number.");
            return;
        }

        Expense expense = expenses.get(number - 1);

        System.out.print("Enter new name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty() || name.contains("|")) {
            System.out.println("Invalid name. Expense was not changed.");
            return;
        }

        System.out.print("Enter new amount: ");
        double amount;

        try {
            amount = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Expense was not changed.");
            return;
        }

        if (amount <= 0 || !Double.isFinite(amount)) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        System.out.print("Enter new category: ");
        String category = scanner.nextLine().trim();

        if (category.isEmpty() || category.contains("|")) {
            System.out.println("Invalid category. Expense was not changed.");
            return;
        }

        System.out.print("Enter new date (YYYY-MM-DD): ");
        LocalDate date;

        try {
            date = LocalDate.parse(scanner.nextLine());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use YYYY-MM-DD. Expense was not changed.");
            return;
        }

        expense.setName(name);
        expense.setAmount(amount);
        expense.setCategory(category);

        expenses.set(number - 1, new Expense(name, amount, category, date));

        System.out.println("Expense updated successfully!");
    }

    public static void deleteExpense(Scanner scanner, ArrayList<Expense> expenses) {
        if (expenses.isEmpty()) {
            System.out.println("There are no expenses to delete.");
            return;
        }

        viewExpenses(expenses);
        System.out.print("Enter the expense number to delete: ");

        int number;

        try {
            number = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return;
        }

        if (number < 1 || number > expenses.size()) {
            System.out.println("Invalid expense number.");
            return;
        }

        expenses.remove(number - 1);
        System.out.println("Expense deleted successfully!");
    }

    public static void monthlySummary(
            Scanner scanner, ArrayList<Expense> expenses) {

        System.out.print("Enter month (YYYY-MM): ");
        YearMonth month;

        try {
            month = YearMonth.parse(scanner.nextLine());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid month. Use YYYY-MM.");
            return;
        }

        double total = 0;
        int count = 0;

        System.out.println("\n===== MONTHLY SUMMARY: " + month + " =====");

        for (Expense e : expenses) {
            if (YearMonth.from(e.getDate()).equals(month)) {
                System.out.printf("%s - $%.2f - %s%n",
                        e.getName(), e.getAmount(), e.getCategory());

                total += e.getAmount();
                count++;
            }
        }

        System.out.println("Number of expenses: " + count);
        System.out.printf("Total spending: $%.2f%n", total);
    }

    public static ArrayList<Expense> loadExpenses() {
        ArrayList<Expense> expenses = new ArrayList<>();
        File file = new File("expenses.txt");

        if (!file.exists()) {
            return expenses;
        }

        try {
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split("\\|", 4);

                if (parts.length == 3 || parts.length == 4) {
                    try {
                        String name = parts[0];
                        double amount = Double.parseDouble(parts[1]);
                        String category = parts[2];

                        // Older records without a date use today's date.
                        LocalDate date = parts.length == 4
                                ? LocalDate.parse(parts[3])
                                : LocalDate.now();

                        if (!name.isEmpty() && !category.isEmpty()
                                && !name.contains("|") && !category.contains("|")
                                && amount > 0 && Double.isFinite(amount)) {
                            expenses.add(new Expense(name, amount, category, date));
                        }
                    } catch (NumberFormatException | DateTimeParseException e) {
                        System.out.println("Skipping an invalid expense record.");
                    }
                }
            }

            fileScanner.close();

        } catch (IOException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }

        return expenses;
    }

    public static void saveExpenses(ArrayList<Expense> expenses) {
        try {
            FileWriter writer = new FileWriter("expenses.txt");

            for (Expense e : expenses) {
                writer.write(e.getName() + "|"
                        + e.getAmount() + "|"
                        + e.getCategory() + "|"
                        + e.getDate()
                        + System.lineSeparator());
            }

            writer.close();
            System.out.println("Expenses saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }
}
