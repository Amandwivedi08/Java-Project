package models;

/**
 * Budget model class representing a budget limit for a category
 * Tracks spending against set limits
 */
public class Budget {
    private int budgetId;
    private String category;
    private double limit;
    private double spent;
    private String month;
    private int year;
    private boolean isActive;

    /**
     * Constructor to create a new Budget
     * @param category Category for this budget
     * @param limit Budget limit amount
     */
    public Budget(String category, double limit) {
        this.category = category;
        this.limit = limit;
        this.spent = 0.0;
        this.isActive = true;
    }

    /**
     * Constructor with month and year
     * @param category Category for this budget
     * @param limit Budget limit amount
     * @param month Month (e.g., "January")
     * @param year Year
     */
    public Budget(String category, double limit, String month, int year) {
        this(category, limit);
        this.month = month;
        this.year = year;
    }

    // Getters
    public int getBudgetId() {
        return budgetId;
    }

    public String getCategory() {
        return category;
    }

    public double getLimit() {
        return limit;
    }

    public double getSpent() {
        return spent;
    }

    public String getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public boolean isActive() {
        return isActive;
    }

    // Setters
    public void setBudgetId(int budgetId) {
        this.budgetId = budgetId;
    }

    public void setLimit(double limit) {
        this.limit = limit;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    /**
     * Add an expense amount to the spent total
     * @param amount Amount to add
     */
    public void addExpense(double amount) {
        if (amount > 0) {
            this.spent += amount;
        }
    }

    /**
     * Check if budget has been exceeded
     * @return true if spent exceeds limit
     */
    public boolean isExceeded() {
        return spent > limit;
    }

    /**
     * Check if budget is close to limit (within 90%)
     * @return true if spent is >= 90% of limit
     */
    public boolean isNearLimit() {
        return spent >= (limit * 0.9);
    }

    /**
     * Get remaining budget amount
     * @return Remaining amount (can be negative if exceeded)
     */
    public double getRemainingBudget() {
        return limit - spent;
    }

    /**
     * Get percentage of budget used
     * @return Percentage used (0-100+)
     */
    public double getPercentageUsed() {
        if (limit == 0) return 0;
        return (spent / limit) * 100;
    }

    /**
     * Reset spent amount to zero
     */
    public void resetSpent() {
        this.spent = 0.0;
    }

    /**
     * Get budget status as a string
     * @return Status string (SAFE, WARNING, EXCEEDED)
     */
    public String getStatus() {
        if (isExceeded()) {
            return "EXCEEDED";
        } else if (isNearLimit()) {
            return "WARNING";
        } else {
            return "SAFE";
        }
    }

    /**
     * Returns a formatted string representation of the budget
     * @return Formatted budget details
     */
    @Override
    public String toString() {
        return String.format("Category: %s | Limit: ₹%.2f | Spent: ₹%.2f | Remaining: ₹%.2f | Status: %s",
                category, limit, spent, getRemainingBudget(), getStatus());
    }

    /**
     * Returns detailed information about the budget
     * @return Detailed budget string
     */
    public String toDetailedString() {
        return String.format(
                "Budget ID: %d\n" +
                "Category: %s\n" +
                "Limit: ₹%.2f\n" +
                "Spent: ₹%.2f\n" +
                "Remaining: ₹%.2f\n" +
                "Percentage Used: %.2f%%\n" +
                "Status: %s\n" +
                "Active: %s\n",
                budgetId, category, limit, spent, getRemainingBudget(),
                getPercentageUsed(), getStatus(), isActive ? "Yes" : "No"
        );
    }
}