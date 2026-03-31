package com.mycompany.csc325_oop_designreview_lab;

public class Freshman extends Student{

    //Created credits variable to make sure the construction in main can be done properly
    private int credits;

    //Added credits to the constructor because of specs
    public Freshman(String name, short age, int credits) {
        super(name, age);

        this.credits = credits;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    //toString to help show all the information of the Freshman object that is made
    @Override
    public String toString() {
        return "Student: " + getName()
                + "\nAge: " + getAge()
                + "\nCredits: " + getCredits()
                + "\nGPA: " + getGpa();
    }
}
