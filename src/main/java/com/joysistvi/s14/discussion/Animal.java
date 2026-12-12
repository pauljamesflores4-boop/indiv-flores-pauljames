package com.joysistvi.s14.discussion;

// Parent / Super Class
public class Animal {

    private String name;
    private int ageInMonths;

    public Animal(String name, int ageInMonths) {
        this.name = name;
        this.ageInMonths = ageInMonths;
    }

    void eat() {
        System.out.println(name  + " is eating.");
    }
    void makeSound() {
        System.out.println(name + " makes a sound");
    }
    void swim() {

    }

}
