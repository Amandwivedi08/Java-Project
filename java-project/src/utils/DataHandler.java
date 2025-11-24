package utils;

import models.Expense;
import models.Category;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.time.LocalDateTime;

/**
 * DataHandler manages file I/O operations
 * Handles saving and loading expense and category data
 * Uses simple text file format for easy debugging
 */
public class DataHandler {
    private String expenseFilePath;
    private String categoryFilePath;
    private static final String DATA_DIR = "data/";

    /**
     * Constructor - initializes file paths
     */
    public DataHandler() {
        this.expenseFilePath = DATA_DIR + "expenses.txt";
        this.categoryFilePath = DATA_DIR + "categories.txt";
        createDataDirectory();
    }

    /**
     * Create data directory if it doesn't exist
     */
    private void createDataDirectory() {
        File directory = new File(DATA_DIR);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    /**
     * Save expenses to file
     * @param expenses ArrayList of expenses
     * @return true if successful
     */
    public boolean saveExpenses(ArrayList<Expense> expenses) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(expenseFilePath))) {
            for (Expense expense : expenses) {
                // Format: ID|Date|Amount|Category|Description
                writer.println(String.format("%d|%s|%.2f|%s|%s",
                    expense.getExpenseId(),
                    expense.getDate(),
                    expense.getAmount(),
                    expense.getCategory(),
                    expense.getDescription().replace("|", ";")));
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error saving expenses: " + e.getMessage());
            return false;
        }
    }

    /**
     * Load expenses from file
     * @return ArrayList of expenses
     */
    public ArrayList<Expense> loadExpenses() {
        ArrayList<Expense> expenses = new ArrayList<>();
        File file = new File(expenseFilePath);
        
        if (!file.exists()) {
            return expenses; // Return empty list if file doesn't exist
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length >= 5) {
                    try {
                        int id = Integer.parseInt(parts[0]);
                        String date = parts[1];
                        double amount = Double.parseDouble(parts[2]);
                        String category = parts[3];
                        String description = parts[4];
                        
                        Expense expense = new Expense(date, amount, category, description);
                        expense.setExpenseId(id);
                        expenses.add(expense);
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing expense line: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading expenses: " + e.getMessage());
        }
        
        return expenses;
    }

    /**
     * Save categories to file
     * @param categories HashMap of categories
     * @return true if successful
     */
    public boolean saveCategories(HashMap<String, Category> categories) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(categoryFilePath))) {
            for (Category category : categories.values()) {
                // Format: Name|Description|TotalSpent
                writer.println(String.format("%s|%s|%.2f",
                    category.getCategoryName(),
                    category.getDescription().replace("|", ";"),
                    category.getTotalSpent()));
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error saving categories: " + e.getMessage());
            return false;
        }
    }

    /**
     * Load categories from file
     * @return HashMap of categories
     */
    public HashMap<String, Category> loadCategories() {
        HashMap<String, Category> categories = new HashMap<>();
        File file = new File(categoryFilePath);
        
        if (!file.exists()) {
            return categories; // Return empty map if file doesn't exist
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length >= 3) {
                    try {
                        String name = parts[0];
                        String description = parts[1];
                        double totalSpent = Double.parseDouble(parts[2]);
                        
                        Category category = new Category(name, description);
                        category.addToTotal(totalSpent);
                        categories.put(name.toLowerCase(), category);
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing category line: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading categories: " + e.getMessage());
        }
        
        return categories;
    }

    /**
     * Backup data files
     * @return true if successful
     */
    public boolean backupData() {
        try {
            String timestamp = LocalDateTime.now().toString().replace(":", "-");
            
            // Backup expenses
            File expenseFile = new File(expenseFilePath);
            if (expenseFile.exists()) {
                copyFile(expenseFilePath, DATA_DIR + "expenses_backup_" + timestamp + ".txt");
            }
            
            // Backup categories
            File categoryFile = new File(categoryFilePath);
            if (categoryFile.exists()) {
                copyFile(categoryFilePath, DATA_DIR + "categories_backup_" + timestamp + ".txt");
            }
            
            return true;
        } catch (Exception e) {
            System.err.println("Error creating backup: " + e.getMessage());
            return false;
        }
    }

    /**
     * Copy file from source to destination
     * @param source Source file path
     * @param destination Destination file path
     */
    private void copyFile(String source, String destination) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(source));
             PrintWriter writer = new PrintWriter(new FileWriter(destination))) {
            
            String line;
            while ((line = reader.readLine()) != null) {
                writer.println(line);
            }
        }
    }

    /**
     * Validate data files exist and are readable
     * @return true if valid
     */
    public boolean validateDataFiles() {
        File expenseFile = new File(expenseFilePath);
        File categoryFile = new File(categoryFilePath);
        
        // Files don't need to exist, but if they do, they should be readable
        if (expenseFile.exists() && !expenseFile.canRead()) {
            return false;
        }
        
        if (categoryFile.exists() && !categoryFile.canRead()) {
            return false;
        }
        
        return true;
    }

    /**
     * Clear all data (delete files)
     * @return true if successful
     */
    public boolean clearAllData() {
        try {
            File expenseFile = new File(expenseFilePath);
            File categoryFile = new File(categoryFilePath);
            
            if (expenseFile.exists()) {
                expenseFile.delete();
            }
            
            if (categoryFile.exists()) {
                categoryFile.delete();
            }
            
            return true;
        } catch (Exception e) {
            System.err.println("Error clearing data: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get data file size in bytes
     * @return Size of expense file
     */
    public long getExpenseFileSize() {
        File file = new File(expenseFilePath);
        return file.exists() ? file.length() : 0;
    }

    /**
     * Check if data files exist
     * @return true if any data file exists
     */
    public boolean dataExists() {
        File expenseFile = new File(expenseFilePath);
        File categoryFile = new File(categoryFilePath);
        return expenseFile.exists() || categoryFile.exists();
    }

    /**
     * Get last modified time of expense file
     * @return Last modified timestamp or null
     */
    public String getLastModifiedTime() {
        File file = new File(expenseFilePath);
        if (file.exists()) {
            long timestamp = file.lastModified();
            LocalDateTime dateTime = LocalDateTime.ofInstant(
                java.time.Instant.ofEpochMilli(timestamp),
                java.time.ZoneId.systemDefault()
            );
            return dateTime.toString();
        }
        return "Never";
    }

    /**
     * Export data to custom location
     * @param expenses List of expenses
     * @param filepath Custom file path
     * @return true if successful
     */
    public boolean exportToCustomLocation(ArrayList<Expense> expenses, String filepath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filepath))) {
            writer.println("Personal Expense Tracker - Data Export");
            writer.println("Export Date: " + LocalDateTime.now());
            writer.println("Total Expenses: " + expenses.size());
            writer.println("\n" + "=".repeat(80) + "\n");
            
            for (Expense expense : expenses) {
                writer.println(expense.toDetailedString());
                writer.println("-".repeat(80));
            }
            
            return true;
        } catch (IOException e) {
            System.err.println("Error exporting data: " + e.getMessage());
            return false;
        }
    }
}