/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seriesmodel;

import static com.mycompany.seriesmodel.SeriesModel.input;
import java.util.Scanner;


public class Series {
static SeriesModel[] seriesList = new SeriesModel[100];
    static int seriesCount = 0;
    static Scanner input = new Scanner(System.in);
    
    
    public String seriesId;
    public String seriesName;
    public String seriesAge;
    public String seriesNumberOfEpisodes;
    
 

int age;
//arrays
String[] seriesIds = new String[100];
String[] seriesNames = new String[100]; 
String[] seriesAges = new String[100];
String[] NumberOfEpisodes = new String[100];

int sentIndex = 0;// Keeps track of how many series have been added
int updateIndex = 0;        
    
public void NewSeries() {
    System.out.println("Enter the series id: ");
    seriesId = input.nextLine();
    seriesIds[sentIndex] = seriesId;

    System.out.println("Enter the series name: ");
    seriesName = input.nextLine();
    seriesNames[sentIndex] = seriesName;

    while (true) {
    System.out.println("Enter the series age restriction: ");
    seriesAge = input.nextLine();
    seriesAges[sentIndex] = seriesAge;

    if (seriesAge.matches("\\d+")) {
    age = Integer.parseInt(seriesAge);
    if (age >= 2 && age <= 18) {
    break;
    }
    }
        System.out.println("You have entered an incorrect series age!");
    }

    System.out.println("Enter the number of episodes for Extreme Sports: ");
    seriesNumberOfEpisodes = input.nextLine();
    NumberOfEpisodes[sentIndex] = seriesNumberOfEpisodes;

    System.out.println("\nSeries details have successfully been saved");

    sentIndex++; // Move to next empty slot in arrays
}

public void seriesSearch() {
    
    System.out.println("Enter series id to search: ");
    String inputID = input.nextLine();

    for (int i = 0; i < sentIndex; i++) {
    if (seriesIds[i] != null && seriesIds[i].equals(inputID)) {
        
            System.out.println("\n Series ID: " + seriesIds[i]);
            System.out.println(" Series Name: " + seriesNames[i]);
            System.out.println(" Age restriction: " + seriesAges[i]);
            System.out.println(" Number of episodes: " + NumberOfEpisodes[i]);
            
    System.out.println("\nEnter (1) to launch menu or any other key to exit");
    String choice = input.nextLine();
    if (!choice.equals("1")) {
    
    System.exit(0);  // Exit immediately if input is NOT "1"
    }
}
    else{
    System.out.println("Series with Series id: " + inputID + " was not found!"); 
    
    System.out.println("\nEnter (1) to launch menu or any other key to exit");
    String choice = input.nextLine();
    if (!choice.equals("1")) {
    
    System.exit(0);  // Exit immediately if input is NOT "1"
    }
}
}   
}

public void seriesUpdate() {
    System.out.println("Enter series id to update: ");  
    String updateID = input.nextLine();

    boolean found = false; // creates a flag variable that starts as false.

    for (int i = 0; i < sentIndex; i++) {   // loop only over stored series
 if (seriesIds[i].equals(updateID)) {
   found = true;

 System.out.println("Enter the series name: ");      
 seriesNames[i] = input.nextLine();

 // Loop to ensure valid age input
 while (true) {
  System.out.println("Enter the series age restriction: ");
  String updateAge = input.nextLine();

  if (updateAge.matches("\\d+")) {
  age = Integer.parseInt(updateAge);//coverts updateAge into an int 
  
  if (age >= 2 && age <= 18) {
  seriesAges[i] = updateAge;
 break;
}
}
System.out.println("Invalid age! Please enter a number between 2 and 18.");
} 

System.out.println("Enter the number of episodes: ");
NumberOfEpisodes[i] = input.nextLine();

System.out.println("Series updated successfully!");
break; // exit loop once updated
}
}

if (!found) {
    
System.out.println("Series with ID " + updateID + " was not found!");
}
}

public void deleteSeries(){
    
System.out.println("Enter series id to delete: ");   
String delete = input.nextLine();

boolean deleted = false;// Flag to indicate deletion

for (int i = 0; i < sentIndex; i++) {
if (seriesIds[i].equals(delete)) {
    
for (int j = i; j < sentIndex - 1; j++) {
     
     // Move next id, name, age, episodes into current position
                seriesIds[j] = seriesIds[j + 1];
                seriesNames[j] = seriesNames[j + 1];
                seriesAges[j] = seriesAges[j + 1];
                NumberOfEpisodes[j] = NumberOfEpisodes[j + 1];
}
                sentIndex--; // Reduce the count
                deleted = true;// Mark that a message was deleted
                break;
}
}

System.out.println("Are you sure you wanna delete series " + delete + " from the system? Yes (y) to delete." );
String inputDelete = input.nextLine();

if(inputDelete.equals("y")){
System.out.println("Series " + delete + " was deleted!");
}
    System.out.println("\nEnter (1) to launch menu or any other key to exit");
    String choice = input.nextLine();
    if (!choice.equals("1")) {
    
    System.exit(0);  // Exit immediately if input is NOT "1"
    } 
}
public void seriesReport(){

for (int i = 0; i < sentIndex; i++) {
    
        System.out.println("Series ID: " + seriesIds[i]);
        System.out.println("Series Name: " + seriesNames[i]);
        System.out.println("Age restriction: " + seriesAges[i]);
        System.out.println(" Number of episodes: " + NumberOfEpisodes[i]);
        System.out.println("------------------------\n");    
        
        
}

    System.out.println("\nEnter (1) to launch menu or any other key to exit");
    String choice = input.nextLine();
    if (!choice.equals("1")) {
    
    System.exit(0);  // Exit immediately if input is NOT "1"
    }
}
}    

