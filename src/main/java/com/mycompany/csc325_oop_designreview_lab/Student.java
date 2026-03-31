/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */

// ToDo 1: Make this class a child of Human

// ToDo 2: Fix the resulting errors

// ToDo 3: Add a field for GPA and create a setter and a getter

// ToDo 4: Add comments to your code
public class Student extends Human{

    //Variable for gpa calculations. Made it double to be safe
    private double gpa;

    public Student(String name, short age) {
        super(name, age); //Had to use super because it needed to refer to the base class Human
    }

    //#region Override Getters/Setters

    /*
        Had to call override on these two functions because they are abstract in the Human class
    */
    @Override
    public String getAddress() {
        return "";
    }

    @Override
    public void setAddress(String address) {

    }
    //#endregion

    //#region Non-Override Getters/Setters
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    //#endregion


    //Added a toString method, this is for printing out the student information
    @Override
    public String toString() {
        return "Student: " + getName()
                + "\nAge: " + getAge()
                + "\nGPA: " + getGpa();
    }
}
