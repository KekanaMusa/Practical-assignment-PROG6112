/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SectionB;

/**
 *
 * @author lab_services_student
 */
class Student extends Person {
    private int[] marks; // Array to store multiple marks for each student

    // Constructor (uses super to call parent class constructor)
    public Student(String name, String id, int[] marks) {
        super(name, id);
        this.marks = marks;
    }

    // Calculate average mark using a loop
    public double calculateAverage() {
        int sum = 0;
        for (int mark : marks) {  // Enhanced for-loop
            sum += mark;
        }
        return (double) sum / marks.length; // Cast to double for accuracy
    }

    // Determine if student passes or fails (pass mark = 50)
    public String getResult() {
        return calculateAverage() >= 50 ? "Pass" : "Fail";
    }

    // Display a report of the student’s details and results
    public void displayReport() {
        System.out.println("Student: " + getName() + " (" + getId() + ")");
        System.out.print("Marks: ");
        for (int m : marks) {
            System.out.print(m + " "); // Print all marks
        }
        System.out.println(); // Move to new line
        System.out.println("Average: " + calculateAverage());
        System.out.println("Result: " + getResult());
        System.out.println("-------------------");
    }
}
