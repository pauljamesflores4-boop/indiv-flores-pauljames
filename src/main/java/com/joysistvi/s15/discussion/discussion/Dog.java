package com.joysistvi.s15.discussion.discussion;

public class Dog extends Animal {

    private String breed;

    public Dog(String name, int ageInMonths, String breed) {
        super(name, ageInMonths);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }


    // overriding: same name, same parameters, new body.
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof");

    }

    public void eat() {
        super.eat(); // runs the parent's version first
        System.out.println(getName() +  " especially loves dog food.");

    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String toString() {
        return "Type: Dog\n" +
                super.toString() + "\n" +
                "Breed: " + breed;
    }
}