/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;
import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

 public static void main(String[] args) {
     // ToDo 5: Fix the error

     // ToDo 6: Fix the constructor of the Student class

     // Todo 7: Create two classes for Freshman and Senior

     // ToDo 8: The senior class should have a minimum of 85 credits

     // ToDo 9: Add a toString method for the Student class
     // ToDo 10: Add a toString method for the Freshman class
     // ToDo 11: Add a toString method for the Senior class

     // ToDo 12: Set the gpa of the student using the scanner and user
     // 	input and then print the output.

     // ToDo 13: add comments and explain your code

     //Creating a scanner object to get user input
     Scanner scnr = new Scanner(System.in);

     /*
         Had to cast all the constructors as short for the age because it was inputted as ints.
     */
     Student std1= new Student("James", (short) 20);

     //Prompting the user to enter in James' GPA
     System.out.print("What is James' GPA? : ");
     std1.setGpa(scnr.nextDouble());

     /*
        Changed the new Student to Freshmen to match what is correct.
        Changed std1 to just reference the new Freshman call since I think that is what is wanted.
     */
     Freshman std2 = new Freshman("Peter", (short) 20, 12); // name, age, credits

     //Prompting the user to enter in Peter's GPA
     System.out.print("What is Peter's GPA? : ");
     std2.setGpa(scnr.nextDouble());

     //Changed the new Student to Senior to match what is correct
     Senior std3 = new Senior("John", (short) 30, 90);

     //Prompting the user to enter in John's GPA
     System.out.print("What is John's GPA? : ");
     std3.setGpa(scnr.nextDouble());


     System.out.println("\n" + std1 + "\n");

     System.out.println(std2 + "\n");

     //Added another print statement for the senior object to print
     System.out.println(std3 + "\n");
	}

}

