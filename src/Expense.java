import java.time.LocalDate;

/**
 * Represents an individual expense.
 *
 * @author Mehmet
 * @version 2.0
 */
public class Expense {
    private String name;
    private double amount;
    private String category;
    private LocalDate date;

    /**
     * Creates a new expense.
     *
     * @param name the name of the expense
     * @param amount the expense amount
     * @param category the expense category
     * @param date the date of the expense
     */
    public Expense(String name, double amount, String category, LocalDate date) {
        this.name = name;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
