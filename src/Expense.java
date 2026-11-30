
/**
 * Represents an individual expense.
 *
 * @author Mehmet
 * @version 1.0
 */
public class Expense {
    private String name;
    private double amount;
    private String category;

    /**
     * Creates a new expense.
     *
     * @param name the name of the expense
     * @param amount the expense amount
     * @param category the expense category
     */
    public Expense(String name, double amount, String category) {
        this.name = name;
        this.amount = amount;
        this.category = category;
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
}
