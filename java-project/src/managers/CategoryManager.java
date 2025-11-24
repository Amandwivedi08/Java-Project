package managers;

import models.Category;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * CategoryManager handles all category-related operations
 * Manages category creation, retrieval, and total calculations
 */
public class CategoryManager {
    private HashMap<String, Category> categories;

    /**
     * Constructor initializes category map
     */
    public CategoryManager() {
        this.categories = new HashMap<>();
        initializeDefaultCategories();
    }

    /**
     * Initialize default expense categories
     */
    private void initializeDefaultCategories() {
        addCategory(new Category("Food", "Food and dining expenses"));
        addCategory(new Category("Transport", "Transportation and commute"));
        addCategory(new Category("Education", "Books, courses, and study materials"));
        addCategory(new Category("Entertainment", "Movies, games, and recreation"));
        addCategory(new Category("Shopping", "Clothing and personal items"));
        addCategory(new Category("Health", "Medical and fitness expenses"));
        addCategory(new Category("Bills", "Utilities and subscriptions"));
        addCategory(new Category("Other", "Miscellaneous expenses"));
    }

    /**
     * Add a new category
     * @param category Category object to add
     * @return true if successful, false if already exists
     */
    public boolean addCategory(Category category) {
        String name = category.getCategoryName();
        if (categories.containsKey(name.toLowerCase())) {
            return false; // Category already exists
        }
        categories.put(name.toLowerCase(), category);
        return true;
    }

    /**
     * Add a category by name and description
     * @param name Category name
     * @param description Category description
     * @return true if successful
     */
    public boolean addCategory(String name, String description) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        Category category = new Category(name.trim(), description);
        return addCategory(category);
    }

    /**
     * Get a category by name
     * @param name Category name
     * @return Category object or null if not found
     */
    public Category getCategory(String name) {
        if (name == null) return null;
        return categories.get(name.toLowerCase());
    }

    /**
     * Check if a category exists
     * @param name Category name
     * @return true if exists
     */
    public boolean categoryExists(String name) {
        if (name == null) return false;
        return categories.containsKey(name.toLowerCase());
    }

    /**
     * Get all categories
     * @return ArrayList of all categories
     */
    public ArrayList<Category> getAllCategories() {
        return new ArrayList<>(categories.values());
    }

    /**
     * Get all category names
     * @return ArrayList of category names
     */
    public ArrayList<String> getAllCategoryNames() {
        ArrayList<String> names = new ArrayList<>();
        for (Category category : categories.values()) {
            names.add(category.getCategoryName());
        }
        Collections.sort(names);
        return names;
    }

    /**
     * Delete a category
     * @param name Category name
     * @return true if successful, false if not found or if it has expenses
     */
    public boolean deleteCategory(String name) {
        if (name == null) return false;
        
        Category category = getCategory(name);
        if (category == null) {
            return false;
        }
        
        // Check if category has expenses
        if (category.getTotalSpent() > 0) {
            System.out.println("Warning: Category has expenses. Cannot delete.");
            return false;
        }
        
        categories.remove(name.toLowerCase());
        return true;
    }

    /**
     * Update category total when an expense is added
     * @param categoryName Category name
     * @param amount Amount to add
     */
    public void updateCategoryTotal(String categoryName, double amount) {
        Category category = getCategory(categoryName);
        if (category != null) {
            category.addToTotal(amount);
        }
    }

    /**
     * Subtract from category total when an expense is deleted
     * @param categoryName Category name
     * @param amount Amount to subtract
     */
    public void subtractFromCategoryTotal(String categoryName, double amount) {
        Category category = getCategory(categoryName);
        if (category != null) {
            category.subtractFromTotal(amount);
        }
    }

    /**
     * Get total spending across all categories
     * @return Total amount
     */
    public double getTotalSpending() {
        double total = 0;
        for (Category category : categories.values()) {
            total += category.getTotalSpent();
        }
        return total;
    }

    /**
     * Get top N categories by spending
     * @param n Number of top categories
     * @return ArrayList of top categories
     */
    public ArrayList<Category> getTopCategories(int n) {
        ArrayList<Category> allCategories = getAllCategories();
        
        // Sort by total spent in descending order
        allCategories.sort(new Comparator<Category>() {
            @Override
            public int compare(Category c1, Category c2) {
                return Double.compare(c2.getTotalSpent(), c1.getTotalSpent());
            }
        });
        
        // Return top N
        int limit = Math.min(n, allCategories.size());
        return new ArrayList<>(allCategories.subList(0, limit));
    }

    /**
     * Reset all category totals to zero
     */
    public void resetAllTotals() {
        for (Category category : categories.values()) {
            category.resetTotal();
        }
    }

    /**
     * Recalculate all category totals from expenses
     * @param expenses Map of category to total amount
     */
    public void recalculateTotals(HashMap<String, Double> expenseTotals) {
        // Reset all totals first
        resetAllTotals();
        
        // Update from expense totals
        for (String categoryName : expenseTotals.keySet()) {
            Category category = getCategory(categoryName);
            if (category != null) {
                double total = expenseTotals.get(categoryName);
                category.addToTotal(total);
            }
        }
    }

    /**
     * Get category count
     * @return Number of categories
     */
    public int getCategoryCount() {
        return categories.size();
    }

    /**
     * Update category description
     * @param name Category name
     * @param newDescription New description
     * @return true if successful
     */
    public boolean updateCategoryDescription(String name, String newDescription) {
        Category category = getCategory(name);
        if (category != null) {
            category.setDescription(newDescription);
            return true;
        }
        return false;
    }

    /**
     * Set categories from loaded data
     * @param loadedCategories HashMap of categories
     */
    public void setCategories(HashMap<String, Category> loadedCategories) {
        this.categories = loadedCategories;
    }

    /**
     * Get categories as HashMap (for saving)
     * @return HashMap of categories
     */
    public HashMap<String, Category> getCategoriesMap() {
        return new HashMap<>(categories);
    }

    /**
     * Print all categories with details
     */
    public void displayAllCategories() {
        if (categories.isEmpty()) {
            System.out.println("No categories available.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("ALL CATEGORIES");
        System.out.println("=".repeat(80));
        
        ArrayList<Category> sortedCategories = getAllCategories();
        sortedCategories.sort(Comparator.comparing(Category::getCategoryName));
        
        for (Category category : sortedCategories) {
            System.out.println(category.toString());
        }
        System.out.println("=".repeat(80));
        System.out.printf("Total Categories: %d | Total Spending: ₹%.2f\n", 
            getCategoryCount(), getTotalSpending());
        System.out.println("=".repeat(80));
    }
}