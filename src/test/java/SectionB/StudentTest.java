/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package SectionB;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author lab_services_student
 */
public class StudentTest {
    
 @Test
    public void testCalculateAverage() {
        int[] marks = {50, 60, 70};  // average = 60
        Student s = new Student("Test", "T001", marks);// id(T001)
        assertEquals(60.0, s.calculateAverage());
    }

    // Test that a student passes when average >= 50
    @Test
    public void testPassResult() {
        int[] marks = {60, 70, 80};  // average = 70
        Student s = new Student("Test", "T002", marks);
        assertEquals("Pass", s.getResult());
    }

    // Test that a student fails when average < 50
    @Test
    public void testFailResult() {
        int[] marks = {30, 40, 45};  // average = 38.3
        Student s = new Student("Test", "T003", marks);
        assertEquals("Fail", s.getResult());
    }
}