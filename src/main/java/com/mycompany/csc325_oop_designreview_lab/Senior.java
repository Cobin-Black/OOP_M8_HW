package com.mycompany.csc325_oop_designreview_lab;

public class Senior extends Student{

    //Created credits variable to make sure the construction in main can be done properly
    private int credits;

    //Added credits to the constructor because of specs
    public Senior(String name, short age, int credits) {
        super(name, age);

        this.credits = credits;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        //To make sure the credits is only set when it is 85 or larger
        if(credits >= 85)
        {
            this.credits = credits;
        }
    }

    //toString to help show all the information of the Senior object that is made
    @Override
    public String toString() {
        return "Student: " + getName()
                + "\nAge: " + getAge()
                + "\nCredits: " + getCredits()
                + "\nGPA: " + getGpa();
    }
}
