import java.util.Scanner;

/**
 * Robust Student Record Management System
 * Features: Parallel array storage, Static management logic, Error Handling.
 */
public class StudentSystem {

    // Global Static Variables (Data Storage)
    private static final int MAX_STUDENTS = 100;
    private static String[] names = new String[MAX_STUDENTS];
    private static int[] ids = new int[MAX_STUDENTS];
    private static int[] ages = new int[MAX_STUDENTS];
    private static double[] grades = new double[MAX_STUDENTS];
    
    private static int totalStudents = 0; // Tracks number of students added
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=== Student Record Management System ===");

        while (running) {
            displayMenu();
            int choice = getValidIntInput("Select an option: ");

            switch (choice) {
                case 1: addStudent(); break;
                case 2: updateStudent(); break;
                case 3: viewStudents(); break;
                case 4: 
                    running = false; 
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default: 
                    System.out.println("Error: Invalid option. Please choose 1-4.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n--- Administrator Interface ---");
        System.out.println("1. Add New Student");
        System.out.println("2. Update Student Information");
        System.out.println("3. View Student Details");
        System.out.println("4. Exit");
    }

    // --- Student Management Logic ---

    private static void addStudent() {
        if (totalStudents >= MAX_STUDENTS) {
            System.out.println("Error: Database full. Cannot add more students.");
            return;
        }

        System.out.print("Enter Student Name: ");
        names[totalStudents] = scanner.next();
        
        ids[totalStudents] = getValidIntInput("Enter Student ID: ");
        ages[totalStudents] = getValidIntInput("Enter Student Age: ");
        
        System.out.print("Enter Student Grade: ");
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a numerical grade.");
            scanner.next();
        }
        grades[totalStudents] = scanner.nextDouble();

        totalStudents++;
        System.out.println("Student added successfully!");
    }

    private static void updateStudent() {
        int searchId = getValidIntInput("Enter Student ID to update: ");
        int index = findStudentIndex(searchId);

        if (index == -1) {
            System.out.println("Error: Student ID " + searchId + " not found.");
            return;
        }

        System.out.print("Enter New Name (Current: " + names[index] + "): ");
        names[index] = scanner.next();
        ages[index] = getValidIntInput("Enter New Age: ");
        
        System.out.print("Enter New Grade: ");
        grades[index] = scanner.nextDouble();

        System.out.println("Student record updated successfully.");
    }

    private static void viewStudents() {
        if (totalStudents == 0) {
            System.out.println("No records found.");
            return;
        }

        System.out.println("\n--- Registered Students ---");
        System.out.printf("%-10s %-15s %-5s %-5s\n", "ID", "Name", "Age", "Grade");
        for (int i = 0; i < totalStudents; i++) {
            System.out.printf("%-10d %-15s %-5d %-5.2f\n", ids[i], names[i], ages[i], grades[i]);
        }
    }

    // --- Helper Methods ---

    private static int findStudentIndex(int id) {
        for (int i = 0; i < totalStudents; i++) {
            if (ids[i] == id) return i;
        }
        return -1;
    }

    private static int getValidIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a whole number.");
            scanner.next();
            System.out.print(prompt);
        }
        return scanner.nextInt();
    }
}