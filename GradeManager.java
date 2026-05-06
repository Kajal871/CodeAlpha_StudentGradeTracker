// GradeManager.java
// This class handles everything related to managing students
// Adding students, showing reports, searching - all happens here
// Author: kajal kurmi

import java.util.ArrayList;
import java.util.Scanner;

public class GradeManager {

    // This list holds all the students we add
    // We use ArrayList because we don't know how many students there will be
    // Unlike a normal array, ArrayList can grow automatically
    private ArrayList<Student> students = new ArrayList<>();

    // Scanner is used to read whatever the user types
    private Scanner scanner = new Scanner(System.in);

    // This method asks the user for student details
    // and adds that student to our list
    public void addStudent() {
        System.out.println("\n===== ADD NEW STUDENT =====");

        // Ask for the student's name
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        // Ask for roll number
        // parseInt converts the typed text into a number
        System.out.print("Enter Roll Number: ");
        int roll = Integer.parseInt(scanner.nextLine());

        // Ask how many subjects this student has
        System.out.print("How many subjects? ");
        int subjectCount = Integer.parseInt(scanner.nextLine());

        // Create an array big enough to hold all subject grades
        double[] grades = new double[subjectCount];

        // Ask grade for each subject one by one
        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Enter grade for Subject " + (i + 1) + ": ");
            grades[i] = Double.parseDouble(scanner.nextLine());
        }

        // Now create a Student object using all the info we collected
        Student student = new Student(name, roll, grades);

        // Add this student to our list
        students.add(student);

        System.out.println("\nStudent added successfully!");
    }

    // This method prints a full report of all students
    // Shows their average, highest, lowest grade and grade letter
    public void displayReport() {

        // If no students have been added yet, just say so and stop
        if (students.isEmpty()) {
            System.out.println("\nNo students added yet!");
            return;
        }

        // Print the report header
        System.out.println("\n+------+------------------+----------+----------+----------+-------+");
        System.out.println("|                  STUDENT GRADE SUMMARY REPORT                    |");
        System.out.println("+------+------------------+----------+----------+----------+-------+");
        System.out.printf("| %-4s | %-16s | %-8s | %-8s | %-8s | %-5s |%n",
                "Roll", "Name", "Average", "Highest", "Lowest", "Grade");
        System.out.println("+------+------------------+----------+----------+----------+-------+");

        // Go through each student and print their info in a row
        for (Student s : students) {
            System.out.printf("| %-4d | %-16s | %-8.2f | %-8.2f | %-8.2f | %-5s |%n",
                    s.getRollNumber(),
                    s.getName(),
                    s.getAverage(),
                    s.getHighest(),
                    s.getLowest(),
                    s.getGradeLetter()
            );
        }

        // Print the bottom summary
        System.out.println("+------+------------------+----------+----------+----------+-------+");
        System.out.println("Total Students : " + students.size());
        System.out.printf("Class Average  : %.2f%n", getClassAverage());
        System.out.println("Class Topper   : " + getTopper());
        System.out.println("+-------------------------------------------------------------------+");
    }

    // This method calculates the average of all students averages
    // It tells us how the whole class is doing overall
    private double getClassAverage() {
        double total = 0;

        // Add up every student's average
        for (Student s : students) {
            total = total + s.getAverage();
        }

        // Divide by number of students to get class average
        return total / students.size();
    }

    // This method finds which student has the highest average
    // That student is the class topper
    private String getTopper() {
        // Start by assuming the first student is the topper
        Student topper = students.get(0);

        // Compare with every other student
        for (Student s : students) {
            if (s.getAverage() > topper.getAverage()) {
                // This student has a better average, they are the new topper
                topper = s;
            }
        }

        // Return topper name along with their average
        return topper.getName() + " (" + String.format("%.2f", topper.getAverage()) + ")";
    }

    // This method lets us search for a specific student
    // by entering their roll number
    public void searchStudent() {
        System.out.print("\nEnter Roll Number to search: ");
        int roll = Integer.parseInt(scanner.nextLine());

        // Go through the list and check each student's roll number
        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                // Found the student, print their details
                System.out.println("\n===== STUDENT FOUND =====");
                System.out.println("Name    : " + s.getName());
                System.out.println("Average : " + String.format("%.2f", s.getAverage()));
                System.out.println("Highest : " + s.getHighest());
                System.out.println("Lowest  : " + s.getLowest());
                System.out.println("Grade   : " + s.getGradeLetter());
                return;
            }
        }

        // If we checked everyone and didn't find them
        System.out.println("Student not found!");
    }
}