package managers;

import models.Expense;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

/**
 * ExpenseManager handles all expense-related operations
 * Implements CRUD operations and expense filtering
 */
public class ExpenseManager {
    private ArrayList<Expense> expenses;
    private int nextId;

    /**
     * Constructor initializes expense list
     */
    public ExpenseManager() {
        this.expenses = new ArrayList<>();
        this.nextId = 1;
    }

    /**
     * Add a new expense to the system
     * @param expense Expense object to add
     * @return true if successful, false otherwise
     */
    public boolean addExpense(Expense expense) {
        try {
            expense.setExpenseId(nextId++);
            expenses.add(expense);
            return true;
        } catch (Exception e) {
            System.err.println("Error adding expense: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get a specific expense by ID
     * @param id Expense ID
     * @return Expense object or null if not found
     */
    public Expense getExpense(int id) {
        for (Expense expense : expenses) {
            if (expense.getExpenseId() == id) {
                return expense;
            }
        }
        return null;
    }

    /**
     * Get all expenses
     * @return ArrayList of all expenses
     */
    public ArrayList<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }

    /**
     * Update an existing expense
     * @param id Expense ID to update
     * @param updatedExpense New expense data
     * @return true if successful, false if not found
     */
    public boolean updateExpense(int id, Expense updatedExpense) {
        Expense existing = getExpense(id);
        if (existing != null) {
            existing.setDate(updatedExpense.getDate());
            existing.setAmount(updatedExpense.getAmount());
            existing.setCategory(updatedExpense.getCategory());
            existing.setDescription(updatedExpense.getDescription());
            return true;
        }
        return false;
    }

    /**
     * Delete an expense by ID
     * @param id Expense ID to delete
     * @return true if successful, false if not found
     */
    public boolean deleteExpense(int id) {
        Expense expense = getExpense(id);
        if (expense != null) {
            expenses.remove(expense);
            return true;
        }
        return false;
    }

    /**
     * Get expenses filtered by category
     * @param category Category name
     * @return ArrayList of expenses in that category
     */
    public ArrayList<Expense> getExpensesByCategory(String category) {
        ArrayList<Expense> filtered = new ArrayList<>();
        for (Expense expense : expenses) {
            if (expense.getCategory().equalsIgnoreCase(category)) {
                filtered.add(expense);
            }
        }
        return filtered;
    }

    /**
     * Get expenses filtered by month and year
     * @param month Month (1-12)
     * @param year Year
     * @return ArrayList of expenses in that month
     */
    public ArrayList<Expense> getExpensesByMonth(int month, int year) {
        ArrayList<Expense> filtered = new ArrayList<>();
        String monthStr = String.format("%02d", month);
        String yearStr = String.valueOf(year);
        
        for (Expense expense : expenses) {
            String date = expense.getDate();
            // Expecting date format: DD-MM-YYYY
            if (date.length() >= 10) {
                String expenseMonth = date.substring(3, 5);
                String expenseYear = date.substring(6, 10);
                
                if (expenseMonth.equals(monthStr) && expenseYear.equals(yearStr)) {
                    filtered.add(expense);
                }
            }
        }
        return filtered;
    }

    /**
     * Get expenses within a date range
     * @param startDate Start date (DD-MM-YYYY)
     * @param endDate End date (DD-MM-YYYY)
     * @return ArrayList of expenses in range
     */
    public ArrayList<Expense> getExpensesByDateRange(String startDate, String endDate) {
        ArrayList<Expense> filtered = new ArrayList<>();
        // Simple string comparison works for DD-MM-YYYY format
        for (Expense expense : expenses) {
            String expDate = expense.getDate();
            if (expDate.compareTo(startDate) >= 0 && expDate.compareTo(endDate) <= 0) {
                filtered.add(expense);
            }
        }
        return filtered;
    }

    /**
     * Calculate total of all expenses
     * @return Total amount
     */
    public double getTotalExpenses() {
        double total = 0;
        for (Expense expense : expenses) {
            total += expense.getAmount();
        }
        return total;
    }

    /**
     * Calculate total by category
     * @return HashMap with category as key and total as value
     */
    public HashMap<String, Double> getTotalByCategory() {
        HashMap<String, Double> categoryTotals = new HashMap<>();
        
        for (Expense expense : expenses) {
            String category = expense.getCategory();
            double amount = expense.getAmount();
            
            categoryTotals.put(category, 
                categoryTotals.getOrDefault(category, 0.0) + amount);
        }
        
        return categoryTotals;
    }

    /**
     * Get count of expenses
     * @return Number of expenses
     */
    public int getExpenseCount() {
        return expenses.size();
    }

    /**
     * Clear all expenses (use with caution)
     */
    public void clearAllExpenses() {
        expenses.clear();
        nextId = 1;
    }

    /**
     * Set the expense list (used when loading from file)
     * @param expenses List of expenses
     */
    public void setExpenses(ArrayList<Expense> expenses) {
        this.expenses = expenses;
        // Update nextId to be greater than max existing ID
        int maxId = 0;
        for (Expense expense : expenses) {
            if (expense.getExpenseId() > maxId) {
                maxId = expense.getExpenseId();
            }
        }
        this.nextId = maxId + 1;
    }

    /**
     * Search expenses by description keyword
     * @param keyword Keyword to search
     * @return ArrayList of matching expenses
     */
    public ArrayList<Expense> searchByDescription(String keyword) {
        ArrayList<Expense> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        
        for (Expense expense : expenses) {
            if (expense.getDescription().toLowerCase().contains(lowerKeyword)) {
                results.add(expense);
            }
        }
        
        return results;
    }

    /**
     * Get expenses above a certain amount
     * @param amount Minimum amount
     * @return ArrayList of expenses above amount
     */
    public ArrayList<Expense> getExpensesAboveAmount(double amount) {
        ArrayList<Expense> filtered = new ArrayList<>();
        for (Expense expense : expenses) {
            if (expense.getAmount() >= amount) {
                filtered.add(expense);
            }
        }
        return filtered;
    }
}