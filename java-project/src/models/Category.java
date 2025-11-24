package models;

import java.time.LocalDateTime;

/**
 * Category model class representing an expense category
 * Tracks category details and total spending
 */
public class Category {
    private String categoryName;
    private String description;
    private double totalSpent;
    private LocalDateTime createdAt;

    /**
     * Constructor to create a new Category
     * @param categoryName Name of the category
     * @param description Description of the category
     */
    public Category(String categoryName, String description) {
        this.categoryName = categoryName;
        this.description = description;
        this.totalSpent = 0.0;
        this.createdAt = LocalDateTime.now();
    }

    /**
     * Overloaded constructor with default description
     * @param categoryName Name of the category
     */
    public Category(String categoryName) {
        this(categoryName, "");
    }

    // Getters
    public String getCategoryName() {
        return categoryName;
    }

    public String getDescription() {
        return description;
    }

    public double getTotalSpent() {
        return totalSpent;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Add an amount to the total spent in this category
     * @param amount Amount to add
     */
    public void addToTotal(double amount) {
        if (amount > 0) {
            this.totalSpent += amount;
        }
    }

    /**
     * Subtract an amount from the total spent (used when deleting expenses)
     * @param amount Amount to subtract
     */
    public void subtractFromTotal(double amount) {
        if (amount > 0) {
            this.totalSpent -= amount;
            if (this.totalSpent < 0) {
                this.totalSpent = 0;
            }
        }
    }

    /**
     * Reset the total spent to zero
     */
    public void resetTotal() {
        this.totalSpent = 0.0;
    }

    /**
     * Returns a formatted string representation of the category
     * @return Formatted category details
     */
    @Override
    public String toString() {
        return String.format("Category: %s | Total Spent: ₹%.2f | Description: %s",
                categoryName, totalSpent, description);
    }

    /**
     * Returns detailed information about the category
     * @return Detailed category string
     */
    public String toDetailedString() {
        return String.format(
                "Category Name: %s\n" +
                "Description: %s\n" +
                "Total Spent: ₹%.2f\n" +
                "Created At: %s\n",
                categoryName, description, totalSpent, createdAt.toString()
        );
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Category category = (Category) obj;
        return categoryName.equalsIgnoreCase(category.categoryName);
    }

    @Override
    public int hashCode() {
        return categoryName.toLowerCase().hashCode();
    }
}