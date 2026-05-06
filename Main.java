// Main.java
// This is the starting point of the entire program
// Everything begins from the main method here
// Author: kajal kurmi


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Create a GradeManager object
        // This gives us access to all the methods we wrote
        GradeManager manager = new GradeManager();

        // Scanner to read user input
        Scanner scanner = new Scanner(System.in);

        // Welcome message when program starts
        System.out.println("+------------------------------------+");
        System.out.println("|     STUDENT GRADE TRACKER v1.0    |");
        System.out.println("|      CodeAlpha Java Internship     |");
        System.out.println("+------------------------------------+");

        // This variable controls the menu loop
        // As long as it is true, menu keeps showing
        boolean running = true;

        while (running) {

            // Show the menu options every time
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Add New Student");
            System.out.println("2. View Full Report");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            // Read what the user typed
            String choice = scanner.nextLine();

            // Based on what user typed, run the right method
            switch (choice) {

                case "1":
                    // User wants to add a new student
                    manager.addStudent();
                    break;

                case "2":
                    // User wants to see the full report
                    manager.displayReport();
                    break;

                case "3":
                    // User wants to search for a student
                    manager.searchStudent();
                    break;

                case "4":
                    // User wants to exit the program
                    System.out.println("\nThank you for using Student Grade Tracker!");
                    System.out.println("Goodbye!");
                    running = false; // This stops the while loop
                    break;

                default:
                    // User typed something that is not 1, 2, 3 or 4
                    System.out.println("Invalid option! Please choose 1, 2, 3 or 4.");
                    break;
            }
        }

        // Close scanner when program ends
        scanner.close();
    }
}