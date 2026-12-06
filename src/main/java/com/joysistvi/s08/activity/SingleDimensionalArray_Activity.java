package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }
        System.out.print("\nNumbers entered: ");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        int sum = 0;
        int highest = numbers[0];
        int lowest = numbers[0];

        for (int i = 0; i < numbers.length; i++) {

            sum += numbers[i];

            if (numbers[i] > highest) {
                highest = numbers[i];
            }

            if (numbers[i] < lowest) {
                lowest = numbers[i];
            }
        }

        double average = (double) sum / numbers.length;
        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);
        input.close();
    }
}