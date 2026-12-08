package com.joysistvi.s11.activity;

public class MathMethods_Activity {

    public static void main(String[] args) {

        // 1. Math.abs()
        // Returns the absolute value of a number.
        double absolute = Math.abs(-89.12);
        System.out.println("Math.abs(): " + absolute);

        // 2. Math.max()
        // Returns the greater value between two numbers.
        int maximum = Math.max(25, 90);
        System.out.println("Math.max(): " + maximum);

        // 3. Math.min()
        // Returns the smaller value between two numbers.
        int minimum = Math.min(15, 50);
        System.out.println("Math.min(): " + minimum);

        // 4. Math.pow()
        // Raises a number to a specified power.
        double power = Math.pow(3, 4);
        System.out.println("Math.pow(): " + power);

        // 5. Math.sqrt()
        // Returns the square root of a number.
        double squareRoot = Math.sqrt(144);
        System.out.println("Math.sqrt(): " + squareRoot);

        // 6. Math.round()
        // Rounds a decimal number to the nearest whole number.
        long rounded = Math.round(8.7);
        System.out.println("Math.round(): " + rounded);

        // 7. Math.ceil()
        // Rounds a number up to the nearest integer value.
        double ceiling = Math.ceil(6.2);
        System.out.println("Math.ceil(): " + ceiling);

        // 8. Math.floor()
        // Rounds a number down to the nearest integer value.
        double floor = Math.floor(6.8);
        System.out.println("Math.floor(): " + floor);

        // 9. Math.random()
        // Generates a random double from 0.0 up to 1.0.
        double random = Math.random();
        System.out.println("Math.random(): " + random);

        // 10. Math.exp()
        // Calculates e raised to the given power.
        double exponential = Math.exp(2);
        System.out.println("Math.exp(): " + exponential);

    }
}