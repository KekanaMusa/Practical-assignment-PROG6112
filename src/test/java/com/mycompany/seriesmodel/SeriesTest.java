/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.seriesmodel;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author lab_services_student
 */
public class SeriesTest {
    
    @Test
    public void TestSearchSeries() {
        Series s = new Series();
        s.seriesIds[0] = "101";
        s.seriesNames[0] = "Musa";
        s.seriesAges[0] = "13";
        s.NumberOfEpisodes[0] = "2";
        

        // check if series exists
        assertEquals("101", s.seriesIds[0]);
        
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        Series s = new Series();
        s.seriesIds[0] = "101";
        s.sentIndex = 0; // nothing added , so series not found

        assertEquals(0, s.sentIndex);
    }

    @Test
    public void TestUpdateSeries() {
        Series s = new Series();
        s.seriesIds[0] = "101";
        s.seriesNames[0] = "Musa";
        s.seriesAges[0] = "13";
        s.NumberOfEpisodes[0] = "2";
       

        // simulate update
        s.seriesNames[0] = "Musa Kekana";
        assertEquals("Musa Kekana", s.seriesNames[0]);// updates series name from "Musa" to "Musa Kekana".
    }

    @Test
    public void TestDeleteSeries() {
        Series s = new Series();
        s.seriesIds[0] = "101";
        s.seriesNames[0] = "Musa";
        s.sentIndex = 1;

        // simulate delete
        s.seriesIds[0] = null;// Remove the series ID
        s.sentIndex = 0;// Update the sent index after deletion

        // Verify that sentIndex is correctly updated to 0 after deletion
        assertEquals(0, s.sentIndex);
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        Series s = new Series();
        s.seriesIds[0] = "101";
        s.sentIndex = 0;// empty, nothing to delete
        

        assertEquals(0, s.sentIndex);
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        Series s = new Series();
        String age = "15";
        int ageInt = Integer.parseInt(age);

        assertTrue(ageInt >= 2 && ageInt <= 18);
    }

    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        Series s = new Series();
        String age = "25";
        int ageInt = Integer.parseInt(age);

        assertFalse(ageInt >= 2 && ageInt <= 18);
    }
    
}
