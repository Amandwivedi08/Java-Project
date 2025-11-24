package managers;

import models.Expense;
import models.Category;
import models.Budget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ReportGenerator creates various financial reports and analytics
 * Handles monthly reports, category reports, and data exports
 */
public class ReportGenerator {
    private ExpenseManager expenseManager;
    private CategoryManager categoryManager;

    /**
     * Constructor
     * @param expenseManager Reference to expense manager
     * @param categoryManager Reference to category manager
     */
    public ReportGenerator(ExpenseManager expenseManager, CategoryManager categoryManager) {
        this.expenseManager = expenseManager;
        this.categoryManager = categoryManager;
    }

    /**
     * Generate monthly expense report
     * @param month Month (1-12)
     * @param year Year
     * @return Formatted report string
     */
    public String generateMonthlyReport(int month, int year) {
        StringBuilder report = new StringBuilder();
        ArrayList<Expense> monthlyExpenses = expenseManager.getExpensesByMonth(month, year);
        
        String[] monthNames = {"", "January", "February", "March", "April", "May", "June",
                               "July", "August", "September", "October", "November", "December"};
        String monthName = monthNames[month];
        
        report.append("\n").append("=".repeat(80)).append("\n");
        report.append(String.format("MONTHLY EXPENSE REPORT - %s %d\n", monthName, year));
        report.append("=".repeat(80)).append("\n");
        
        if (monthlyExpenses.isEmpty()) {
            report.append("No expenses recorded for this month.\n");
            report.append("=".repeat(80)).append("\n");
            return report.toString();
        }
        
        // Calculate totals by category
        HashMap<String, Double> categoryTotals = new HashMap<>();
        double grandTotal = 0;
        
        for (Expense expense : monthlyExpenses) {
            String category = expense.getCategory();
            double amount = expense.getAmount();
            categoryTotals.put(category, categoryTotals.getOrDefault(category, 0.0) + amount);
            grandTotal += amount;
        }
        
        // Display summary
        report.append(String.format("\nTotal Expenses: %d\n", monthlyExpenses.size()));
        report.append(String.format("Grand Total: ₹%.2f\n\n", grandTotal));
        
        report.append("Category-wise Breakdown:\n");
        report.append("-".repeat(80)).append("\n");
        report.append(String.format("%-20s %15s %15s\n", "Category", "Amount", "Percentage"));
        report.append("-".repeat(80)).append("\n");
        
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            String category = entry.getKey();
            double amount = entry.getValue();
            double percentage = (amount / grandTotal) * 100;
            report.append(String.format("%-20s ₹%14.2f %14.2f%%\n", category, amount, percentage));
        }
        
        report.append("-".repeat(80)).append("\n");
        report.append(String.format("%-20s ₹%14.2f %14.2f%%\n", "TOTAL", grandTotal, 100.0));
        report.append("=".repeat(80)).append("\n");
        
        return report.toString();
    }

    /**
     * Generate category-wise expense report
     * @return Formatted report string
     */
    public String generateCategoryReport() {
        StringBuilder report = new StringBuilder();
        HashMap<String, Double> categoryTotals = expenseManager.getTotalByCategory();
        
        report.append("\n").append("=".repeat(80)).append("\n");
        report.append("CATEGORY-WISE EXPENSE REPORT\n");
        report.append("=".repeat(80)).append("\n");
        
        if (categoryTotals.isEmpty()) {
            report.append("No expenses recorded yet.\n");
            report.append("=".repeat(80)).append("\n");
            return report.toString();
        }
        
        double grandTotal = 0;
        for (double amount : categoryTotals.values()) {
            grandTotal += amount;
        }
        
        report.append(String.format("\nTotal Expenses: %d\n", expenseManager.getExpenseCount()));
        report.append(String.format("Grand Total: ₹%.2f\n\n", grandTotal));
        
        report.append(String.format("%-20s %15s %15s %10s\n", 
            "Category", "Amount", "Percentage", "Count"));
        report.append("-".repeat(80)).append("\n");
        
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            String category = entry.getKey();
            double amount = entry.getValue();
            double percentage = (amount / grandTotal) * 100;
            int count = expenseManager.getExpensesByCategory(category).size();
            
            report.append(String.format("%-20s ₹%14.2f %14.2f%% %10d\n", 
                category, amount, percentage, count));
        }
        
        report.append("-".repeat(80)).append("\n");
        report.append(String.format("%-20s ₹%14.2f %14.2f%%\n", "TOTAL", grandTotal, 100.0));
        report.append("=".repeat(80)).append("\n");
        
        return report.toString();
    }

    /**
     * Generate budget status report
     * @param budgets ArrayList of Budget objects
     * @return Formatted report string
     */
    public String generateBudgetReport(ArrayList<Budget> budgets) {
        StringBuilder report = new StringBuilder();
        
        report.append("\n").append("=".repeat(80)).append("\n");
        report.append("BUDGET STATUS REPORT\n");
        report.append("=".repeat(80)).append("\n");
        
        if (budgets.isEmpty()) {
            report.append("No budgets set yet.\n");
            report.append("=".repeat(80)).append("\n");
            return report.toString();
        }
        
        report.append(String.format("\n%-15s %12s %12s %12s %10s %10s\n",
            "Category", "Limit", "Spent", "Remaining", "Used %", "Status"));
        report.append("-".repeat(80)).append("\n");
        
        for (Budget budget : budgets) {
            report.append(String.format("%-15s ₹%11.2f ₹%11.2f ₹%11.2f %9.1f%% %10s\n",
                budget.getCategory(),
                budget.getLimit(),
                budget.getSpent(),
                budget.getRemainingBudget(),
                budget.getPercentageUsed(),
                budget.getStatus()));
        }
        
        report.append("=".repeat(80)).append("\n");
        
        return report.toString();
    }

    /**
     * Generate summary dashboard
     * @return Formatted dashboard string
     */
    public String generateDashboard() {
        StringBuilder dashboard = new StringBuilder();
        
        dashboard.append("\n").append("=".repeat(80)).append("\n");
        dashboard.append("EXPENSE TRACKER DASHBOARD\n");
        dashboard.append("=".repeat(80)).append("\n");
        
        double totalExpenses = expenseManager.getTotalExpenses();
        int expenseCount = expenseManager.getExpenseCount();
        int categoryCount = categoryManager.getCategoryCount();
        
        dashboard.append(String.format("\nTotal Expenses: %d\n", expenseCount));
        dashboard.append(String.format("Total Amount: ₹%.2f\n", totalExpenses));
        dashboard.append(String.format("Categories: %d\n", categoryCount));
        
        if (expenseCount > 0) {
            double avgExpense = totalExpenses / expenseCount;
            dashboard.append(String.format("Average Expense: ₹%.2f\n", avgExpense));
        }
        
        // Top 3 categories
        ArrayList<Category> topCategories = categoryManager.getTopCategories(3);
        if (!topCategories.isEmpty()) {
            dashboard.append("\nTop Spending Categories:\n");
            dashboard.append("-".repeat(80)).append("\n");
            for (int i = 0; i < topCategories.size(); i++) {
                Category cat = topCategories.get(i);
                dashboard.append(String.format("%d. %s: ₹%.2f\n", 
                    i + 1, cat.getCategoryName(), cat.getTotalSpent()));
            }
        }
        
        dashboard.append("=".repeat(80)).append("\n");
        
        return dashboard.toString();
    }

    /**
     * Export all expenses to CSV file
     * @param filename Output filename
     * @return true if successful
     */
    public boolean exportToCSV(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            // Write header
            writer.append("Expense ID,Date,Amount,Category,Description\n");
            
            // Write expense data
            ArrayList<Expense> expenses = expenseManager.getAllExpenses();
            for (Expense expense : expenses) {
                writer.append(String.format("%d,%s,%.2f,%s,\"%s\"\n",
                    expense.getExpenseId(),
                    expense.getDate(),
                    expense.getAmount(),
                    expense.getCategory(),
                    expense.getDescription().replace("\"", "\"\"")));
            }
            
            System.out.println("Data exported successfully to " + filename);
            return true;
            
        } catch (IOException e) {
            System.err.println("Error exporting to CSV: " + e.getMessage());
            return false;
        }
    }

    /**
     * Export category report to CSV
     * @param filename Output filename
     * @return true if successful
     */
    public boolean exportCategoryReportToCSV(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.append("Category,Total Amount,Expense Count,Percentage\n");
            
            HashMap<String, Double> categoryTotals = expenseManager.getTotalByCategory();
            double grandTotal = expenseManager.getTotalExpenses();
            
            for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
                String category = entry.getKey();
                double amount = entry.getValue();
                int count = expenseManager.getExpensesByCategory(category).size();
                double percentage = (amount / grandTotal) * 100;
                
                writer.append(String.format("%s,%.2f,%d,%.2f\n",
                    category, amount, count, percentage));
            }
            
            System.out.println("Category report exported successfully to " + filename);
            return true;
            
        } catch (IOException e) {
            System.err.println("Error exporting category report: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get spending trend analysis
     * @param months Number of past months to analyze
     * @return Formatted trend string
     */
    public String getSpendingTrend(int months) {
        StringBuilder trend = new StringBuilder();
        trend.append("\n").append("=".repeat(80)).append("\n");
        trend.append(String.format("SPENDING TREND - Last %d Months\n", months));
        trend.append("=".repeat(80)).append("\n");
        
        // This is a simplified version - you can enhance with actual date calculations
        trend.append("Feature coming soon: Monthly spending comparison\n");
        trend.append("=".repeat(80)).append("\n");
        
        return trend.toString();
    }
}