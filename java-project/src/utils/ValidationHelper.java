package utils;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * ValidationHelper provides input validation utilities
 * Ensures data integrity and proper formatting
 */
public class ValidationHelper {

    /**
     * Validate date format (DD-MM-YYYY)
     * @param date Date string to validate
     * @return true if valid format
     */
    public static boolean validateDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            return false;
        }
        
        // Pattern for DD-MM-YYYY
        String datePattern = "^(0[1-9]|[12][0-9]|3[01])-(0[1-9]|1[0-2])-(19|20)\\d{2}$";
        Pattern pattern = Pattern.compile(datePattern);
        Matcher matcher = pattern.matcher(date);
        
        if (!matcher.matches()) {
            return false;
        }
        
        // Additional validation for valid day-month combinations
        String[] parts = date.split("-");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);
        
        // Check valid days for each month
        int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        
        // Check for leap year
        if (isLeapYear(year)) {
            daysInMonth[2] = 29;
        }
        
        return day <= daysInMonth[month];
    }

    /**
     * Check if year is a leap year
     * @param year Year to check
     * @return true if leap year
     */
    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    /**
     * Validate amount (must be positive number)
     * @param amount Amount to validate
     * @return true if valid
     */
    public static boolean validateAmount(double amount) {
        return amount > 0 && amount < 1000000; // Max 10 lakhs
    }

    /**
     * Validate amount string
     * @param amountStr Amount string to validate
     * @return true if valid
     */
    public static boolean validateAmountString(String amountStr) {
        if (amountStr == null || amountStr.trim().isEmpty()) {
            return false;
        }
        
        try {
            double amount = Double.parseDouble(amountStr);
            return validateAmount(amount);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validate category name (not null or empty)
     * @param category Category to validate
     * @return true if valid
     */
    public static boolean validateCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            return false;
        }
        
        // Category name should be 2-30 characters
        String trimmed = category.trim();
        return trimmed.length() >= 2 && trimmed.length() <= 30;
    }

    /**
     * Validate description (optional but if provided, should be reasonable length)
     * @param description Description to validate
     * @return true if valid
     */
    public static boolean validateDescription(String description) {
        if (description == null) {
            return true; // null is acceptable (will be converted to empty string)
        }
        
        // Description should not exceed 200 characters
        return description.length() <= 200;
    }

    /**
     * Sanitize input string (remove leading/trailing spaces, prevent injection)
     * @param input Input string
     * @return Sanitized string
     */
    public static String sanitizeInput(String input) {
        if (input == null) {
            return "";
        }
        
        // Trim and remove any potentially harmful characters
        return input.trim()
                   .replaceAll("[<>\"'%;()&+]", ""); // Remove special characters
    }

    /**
     * Check if string is numeric
     * @param str String to check
     * @return true if numeric
     */
    public static boolean isNumeric(String str) {
        if (str == null || str.trim().isEmpty()) {
            return false;
        }
        
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Check if string is integer
     * @param str String to check
     * @return true if integer
     */
    public static boolean isInteger(String str) {
        if (str == null || str.trim().isEmpty()) {
            return false;
        }
        
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validate month (1-12)
     * @param month Month to validate
     * @return true if valid
     */
    public static boolean validateMonth(int month) {
        return month >= 1 && month <= 12;
    }

    /**
     * Validate year (reasonable range)
     * @param year Year to validate
     * @return true if valid
     */
    public static boolean validateYear(int year) {
        return year >= 2000 && year <= 2100;
    }

    /**
     * Validate expense ID (positive integer)
     * @param id ID to validate
     * @return true if valid
     */
    public static boolean validateExpenseId(int id) {
        return id > 0;
    }

    /**
     * Validate choice from menu options
     * @param choice User's choice
     * @param min Minimum valid option
     * @param max Maximum valid option
     * @return true if valid
     */
    public static boolean validateChoice(int choice, int min, int max) {
        return choice >= min && choice <= max;
    }

    /**
     * Format amount to 2 decimal places
     * @param amount Amount to format
     * @return Formatted string
     */
    public static String formatAmount(double amount) {
        return String.format("%.2f", amount);
    }

    /**
     * Validate filename for export
     * @param filename Filename to validate
     * @return true if valid
     */
    public static boolean validateFilename(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            return false;
        }
        
        // Check for invalid characters in filename
        String invalidChars = "[\\\\/:*?\"<>|]";
        Pattern pattern = Pattern.compile(invalidChars);
        Matcher matcher = pattern.matcher(filename);
        
        return !matcher.find() && filename.length() <= 255;
    }

    /**
     * Parse integer safely with default value
     * @param str String to parse
     * @param defaultValue Default value if parsing fails
     * @return Parsed integer or default
     */
    public static int parseIntSafe(String str, int defaultValue) {
        try {
            return Integer.parseInt(str.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * Parse double safely with default value
     * @param str String to parse
     * @param defaultValue Default value if parsing fails
     * @return Parsed double or default
     */
    public static double parseDoubleSafe(String str, double defaultValue) {
        try {
            return Double.parseDouble(str.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * Validate email format (for future user management)
     * @param email Email to validate
     * @return true if valid
     */
    public static boolean validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        String emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Pattern pattern = Pattern.compile(emailPattern);
        Matcher matcher = pattern.matcher(email);
        
        return matcher.matches();
    }

    /**
     * Capitalize first letter of string
     * @param str String to capitalize
     * @return Capitalized string
     */
    public static String capitalizeFirst(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    /**
     * Check if string contains only letters
     * @param str String to check
     * @return true if only letters
     */
    public static boolean isAlphabetic(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        
        return str.matches("[a-zA-Z ]+");
    }
}