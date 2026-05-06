/**
 * This class represent a single Student with their name, roll number and grades. It provides methods to calculate the average grade, highest grade, lowest grade and letter grade based on the average.
 * @author kajal kurmi
 * Task: Student Grade Tracker
 */


public class Student {
    // -----INSTANCE VARIABLES------
    // PRIVATE VARIABLES - only accessible within the class
    private String name; // Student's name
    private int rollNumber; // Student's roll number
    private double[] grades; // Array of student's grades

    //------CONSTRUCTOR------
    /**
     * CONSTRUCTOR - called when  new Student object is created. It initializes the instance variables with the provided values.
     * @param name
     * @param rollNumber
     * @param grades
     */

    public Student (String name, int rollNumber, double[] grades) {
        this.name = name; // 'this' keyword is used to refer to the current object's
        this.rollNumber = rollNumber;
        this.grades = grades;
        //-----CALCULATION METHODS------
        /**
         * calculate  and  return the average grade, highest grade, lowest grade and letter grade based on the average.
         */
    }
    public double getAverage() {
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }
    public double getHighest() {
        double highest = grades[0];
        for (double grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }
        return highest;
    }
    public double getLowest() {
        double lowest = grades[0];
        for (double grade : grades) {
            if (grade < lowest) {
                lowest = grade;
            }
        }
        return lowest;
    }
    public String getGradeLetter() {
        double avg= getAverage();
        if (avg >= 90) return "A+";
        else if (avg >=80) return "A";
        else if (avg >=70) return "B";
        else if (avg >=60) return "C";
        else if (avg >=50) return "D";
        else return "F";
    }
    //------GETTERS------
    // GETTER - allow other classes to access the private instance variables
    
    /** Returns student's name */
    public String getName() { return name;}
    /** Returns student's roll number */
    public int getRollNumber() { return rollNumber;}
    /** Returns student's grades */
    public double[] getGrades() { return grades;}
}
