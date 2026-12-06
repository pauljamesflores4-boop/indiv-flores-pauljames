package com.joysistvi.s08.discussion;

import java.util.Scanner;

public class SingleDimensionalArray {
    public static void main(String[] args) {
        String[] cars = {"Sedan", "SUV", "EV", "Pickup", "Van"};

        //System.out.println(cars[0]); // invoke an element from an array
        //System.out.println(cars.length); // get the length of an array
        //System.out.println(cars.length - 1); // get the maximum index position
        // System.out.println(cars[5]); Exception

        // Traverse an array using for loop

        //for(int i = 0; i < cars.length; i++) {
          //  System.out.println(cars[i]);


        // Traverse an array using for loop
        //for (String car : cars) {
          //  System.out.println(car);


        // Declare an array with specified size only

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter Number #" + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.println("\nPrinting all the elements: ");
        for (int number : numbers) {
            System.out.println(number + " ");
        }
        scanner.close();

    }
}
