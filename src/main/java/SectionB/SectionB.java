/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SectionB;

/**
 *
 * @author lab_services_student
 */
public class SectionB {
    
// Main class 

    public static void main(String[] args) {
        // Example data: arrays of marks for each student
        int[] marks1 = {60, 70, 80}; // Should Pass
        int[] marks2 = {40, 50, 45}; // Should Fail
        int[] marks3 = {55, 65, 75}; // Should Pass

        // Create Student objects
        Student s1 = new Student("Alice", "S001", marks1);
        Student s2 = new Student("Bob", "S002", marks2);
        Student s3 = new Student("Charlie", "S003", marks3);

        // Display reports for each student
        s1.displayReport();
        s2.displayReport();
        s3.displayReport();
    }
}
