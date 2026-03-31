package com.mycompany.csc325_oop_designreview_lab;

public class Senior extends Student{
    private int credits;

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
}
