import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Arrays;

/**
 * A robust console application to manage student data and academic marks.
 * The application provides a menu-driven interface for entering student details,
 * marks, and displaying performance summaries.
 *
 * @author Gemini
 * @version 1.0
 */
public class StudentManager {

    public static void main(String[] args) {
        // Scanner object for user input, declared once and used throughout.
        Scanner inputScanner = new Scanner(System.in);

        // --- Data Storage Variables ---
        String studentName = null;
        String kkuId = null;
        int numberOfCourses = 0;
        int[] marks = null;

        // --- State Management Flags ---
        // These flags track whether prerequisite data has been entered.
        boolean hasStudentDetails = false;
        boolean hasMarks = false;

        int userChoice;

        // The main application loop. It continues until the user chooses to exit (option 5).
        do {
            displayMenu();
            userChoice = getMenuChoice(inputScanner);

            // The switch statement directs the program flow based on user's choice.
            switch (userChoice) {
                case 1:
                    // --- Enter Student Details ---
                    System.out.println("\n--- Enter Student Details ---");
                    kkuId = getValidKkuId(inputScanner);
                    studentName = getValidStudentName(inputScanner);
                    numberOfCourses = getValidNumberOfCourses(inputScanner);

                    // Initialize the marks array with the correct size.
                    marks = new int[numberOfCourses];

                    // Update state flags. New details mean old marks are invalid.
                    hasStudentDetails = true;
                    hasMarks = false; // Reset marks status if details are re-entered.

                    System.out.println("\nâœ… Student details have been saved successfully.");
                    break;

                case 2:
                    // --- Enter Marks ---
                    // Prerequisite check: Student details must be entered first.
                    if (!hasStudentDetails) {
                        System.out.println("\nâڑ ï¸ڈ Error: Please enter student details first (Option 1).");
                    } else {
                        System.out.printf("\n--- Enter Marks for %d Courses ---\n", numberOfCourses);
                        enterMarks(inputScanner, marks);
                        hasMarks = true; // Update state flag.
                        System.out.println("\nâœ… All marks have been saved successfully.");
                    }
                    break;

                case 3:
                    // --- Display Marks Info ---
                    // Prerequisite check: Marks must be entered first.
                    if (!hasMarks) {
                        System.out.println("\nâڑ ï¸ڈ Error: Please enter marks first (Option 2).");
                    } else {
                        System.out.println("\n--- Academic Marks Information ---");
                        displayMarksSummary(marks);
                    }
                    break;

                case 4:
                    // --- Display Full Student Details ---
                    // Prerequisite check: Both details and marks are required.
                    if (!hasStudentDetails) {
                         System.out.println("\nâڑ ï¸ڈ Error: Please enter student details first (Option 1).");
                    } else if (!hasMarks) {
                        System.out.println("\nâڑ ï¸ڈ Error: Please enter marks first (Option 2).");
                    } else {
                        System.out.println("\n--- Full Student Report ---");
                        System.out.println("Student Name: " + studentName);
                        System.out.println("KKU ID: " + kkuId);
                        System.out.println("Registered Courses: " + numberOfCourses);
                        System.out.println("------------------------------------");
                        displayMarksSummary(marks);
                    }
                    break;

                case 5:
                    // --- Exit ---
                    System.out.println("\nًں‘‹ Thank you for using the Student Management System. Goodbye!");
                    break;

                default:
                    // --- Invalid Menu Choice ---
                    System.out.println("\nâ‌Œ Invalid choice. Please enter a number between 1 and 5.");
                    break;
            }
            System.out.println(); // Add a blank line for better readability.

        } while (userChoice != 5);

        // Close the scanner to prevent resource leaks.
        inputScanner.close();
    }

    /**
     * Displays the main menu to the user.
     */
    public static void displayMenu() {
        System.out.println("======================================");
        System.out.println("   Student Data Management System");
        System.out.println("======================================");
        System.out.println("1. Enter Student Details");
        System.out.println("2. Enter Marks");
        System.out.println("3. Display Marks Info");
        System.out.println("4. Display Student Details");
        System.out.println("5. Exit");
        System.out.println("--------------------------------------");
    }

    /**
     * Prompts the user for a menu choice and validates it.
     * @param scanner The Scanner object for reading input.
     * @return An integer representing the user's choice.
     */
    public static int getMenuChoice(Scanner scanner) {
        int choice = -1;
        System.out.print("Enter your choice [1-5]: ");
        try {
            choice = scanner.nextInt();
        } catch (InputMismatchException e) {
            // This catch block handles cases where the user enters non-integer input.
            System.out.print("Invalid input. Please enter a number.");
        } finally {
            scanner.nextLine(); // Consume the leftover newline character.
        }
        return choice;
    }

    /**
     * Prompts for and validates the KKU ID number.
     * The loop continues until a valid 9-digit ID starting with '4' is entered.
     * @param scanner The Scanner object for reading input.
     * @return The validated KKU ID as a String.
     */
    public static String getValidKkuId(Scanner scanner) {
        String id;
        while (true) {
            System.out.print("Enter KKU ID Number: ");
            id = scanner.nextLine();
            // Validation criteria: 9 digits long and starts with '4'.
            if (id.length() == 9 && id.startsWith("4") && id.matches("\\d+")) {
                return id;
            } else {
                System.out.println("â‌Œ Invalid ID. Must be exactly 9 digits and start with '4'. Please try again.");
            }
        }
    }

    /**
     * Prompts for the student's name, trims whitespace, and converts to Title Case.
     * @param scanner The Scanner object for reading input.
     * @return The formatted student name.
     */
    public static String getValidStudentName(Scanner scanner) {
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim(); // Read name and trim leading/trailing spaces.

        // Handles empty input for name.
        if (name.isEmpty()) {
            return "No Name Entered";
        }
        
        // Convert the name to Title Case (e.g., "john m doe" -> "John M Doe").
        String[] parts = name.split("\\s+"); // Split by one or more spaces.
        StringBuilder titleCaseName = new StringBuilder();
        for (String part : parts) {
            if (part.length() > 0) {
                 titleCaseName.append(Character.toUpperCase(part.charAt(0)))
                             .append(part.substring(1).toLowerCase())
                             .append(" ");
            }
        }
        return titleCaseName.toString().trim(); // Trim the final space at the end.
    }

    /**
     * Prompts for and validates the number of courses.
     * The loop continues until a valid integer between 1 and 5 is entered.
     * @param scanner The Scanner object for reading input.
     * @return The validated number of courses.
     */
    public static int getValidNumberOfCourses(Scanner scanner) {
        int count;
        while (true) {
            System.out.print("How many courses last semester? [1-5]: ");
            try {
                count = scanner.nextInt();
                if (count >= 1 && count <= 5) {
                    return count;
                } else {
                    System.out.println("â‌Œ Invalid number. Please enter a value between 1 and 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("â‌Œ Invalid input. Please enter a whole number.");
            } finally {
                scanner.nextLine(); // Consume the leftover newline.
            }
        }
    }

    /**
     * Prompts the user to enter marks for each course and validates them.
     * @param scanner The Scanner object for reading input.
     * @param marks The integer array to store the marks in.
     */
    public static void enterMarks(Scanner scanner, int[] marks) {
        for (int i = 0; i < marks.length; i++) {
            while (true) {
                System.out.printf("Enter mark for course %d [0-100]: ", i + 1);
                try {
                    int mark = scanner.nextInt();
                    if (mark >= 0 && mark <= 100) {
                        marks[i] = mark;
                        break; // Exit the validation loop for this course.
                    } else {
                        System.out.println("â‌Œ Invalid mark. Please enter a value between 0 and 100.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("â‌Œ Invalid input. Please enter a whole number for the mark.");
                } finally {
                    scanner.nextLine(); // Consume the leftover newline.
                }
            }
        }
    }
    
    /**
     * Calculates and displays a summary of the student's marks.
     * This includes each mark with pass/fail status, average, max, and min.
     * @param marks The array of marks to be analyzed.
     */
    public static void displayMarksSummary(int[] marks) {
        if (marks.length == 0) {
            System.out.println("No marks to display.");
            return;
        }

        int sum = 0;
        int maxMark = marks[0];
        int minMark = marks[0];

        System.out.println("\n--- Marks List ---");
        for (int i = 0; i < marks.length; i++) {
            int mark = marks[i];
            sum += mark;
            if (mark > maxMark) {
                maxMark = mark;
            }
            if (mark < minMark) {
                minMark = mark;
            }
            // Display each mark with its Pass/Fail status.
            String status = (mark >= 60) ? "(Pass)" : "(Fail)";
            System.out.printf("Course %d: %-3d %s\n", i + 1, mark, status);
        }

        // Calculate average mark. Cast sum to double for accurate division.
        double average = (double) sum / marks.length;

        System.out.println("\n--- Statistics ---");
        System.out.printf("Average Mark: %.2f\n", average);
        System.out.println("Maximum Mark: " + maxMark);
        System.out.println("Minimum Mark: " + minMark);
        System.out.println("------------------------------------");
    }
}


