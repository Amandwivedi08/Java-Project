package models;

import java.time.LocalDateTime;

/**
 * Expense model class representing a single expense entry
 * Contains all attributes and methods for expense management
 */
public class Expense {
    private int expenseId;
    private String date;
    private double amount;
    private String category;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Constructor to create a new Expense
     * @param date Date of expense (DD-MM-YYYY format)
     * @param amount Amount spent
     * @param category Expense category
     * @param description Expense description
     */
    public Expense(String date, double amount, String category, String description) {
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Getters
    public int getExpenseId() {
        return expenseId;
    }

    public String getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // Setters
    public void setExpenseId(int expenseId) {
        this.expenseId = expenseId;
    }

    public void setDate(String date) {
        this.date = date;
        this.updatedAt = LocalDateTime.now();
    }

    public void setAmount(double amount) {
        this.amount = amount;
        this.updatedAt = LocalDateTime.now();
    }

    public void setCategory(String category) {
        this.category = category;
        this.updatedAt = LocalDateTime.now();
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Returns a formatted string representation of the expense
     * @return Formatted expense details
     */
    @Override
    public String toString() {
        return String.format("ID: %d | Date: %s | Amount: ₹%.2f | Category: %s | Description: %s",
                expenseId, date, amount, category, description);
    }

    /**
     * Returns detailed information about the expense
     * @return Detailed expense string
     */
    public String toDetailedString() {
        return String.format(
                "Expense ID: %d\n" +
                "Date: %s\n" +
                "Amount: ₹%.2f\n" +
                "Category: %s\n" +
                "Description: %s\n" +
                "Created At: %s\n" +
                "Last Updated: %s\n",
                expenseId, date, amount, category, description,
                createdAt.toString(), updatedAt.toString()
        );
    }
}