/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seriesmodel;
 import java.util.Scanner;
 public class SeriesModel {
 static Scanner input = new Scanner(System.in);   
    
    public static void main(String[] args) {
        
        
    Series sm = new Series();
        
    System.out.println("LATEST SERIES - 2025");
    System.out.println("****************************");
    System.out.println("Enter (1) to launch menu or any other key to exit");
    String choice = input.nextLine();

    if (!choice.equals("1")) {
    
    System.exit(0);  // Exit immediately if input is NOT "1"
    }
           
    while(true){ 
    System.out.println("\nPlease select one of the following items: \n(1) Capture a new series \n(2) Search for a series \n(3) Update series age registration \n(4) Delete a series \n(5) Print a series report \n(6) Exit Application");  
 
    String option = input.nextLine();  // Read user input as String

    if (option.equals("1")) {
    sm.NewSeries();  
    
    } else if (option.equals("2")) {
    sm.seriesSearch();       
                
    } else if (option.equals("3")) {
    sm.seriesUpdate();
           
    } else if (option.equals("4")) {
    sm.deleteSeries();
              
    } else if (option.equals("5")) {
    sm.seriesReport();
        
    } else if (option.equals("6")) {
                
    System.exit(0);
    } else {
        
    System.out.println("Invalid option, please choose from 1 to 6.");
            }
        }
    }
 }

