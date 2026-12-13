package com.joysistvi.s15.discussion.discussion;


public class Main {

    public static void main(String[] args) {

        // left side CAN, right side RUNS.
        Animal animal = new Animal("Generic Animal", 3);
        Animal cat = new Cat("Speed", 10, "White");
        Animal dog = new Dog("Bantay", 14, "Aspin");


        System.out.println("--- makeSound() ---");
        animal.makeSound();
        dog.makeSound();
        cat.makeSound();

        System.out.println("--- eat() ---");
        dog.eat();
        cat.eat();
    }
}

// inheritance -> polymorphism(method overriding) -> abstraction (abstract class/interface)