package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int secret = 6;
        int tries = 0;

        boolean isCorrect = false;

        while (!isCorrect) {
            System.out.print("Guess the number: ");
            int guess = scanner.nextInt();
            tries++;

            if (guess == secret) {
                isCorrect = true;

            } else if (guess <= secret) {
                System.out.println("Too low");
            } else {
                System.out.println("Too high");
            }
        }
        System.out.println("Correct! You guessed it in " + tries + " tries.");
    }
}
        /*
            while (condition) {
                statement / body of the loop

int i = 1;

        while(i <= 10) {
            System.out.println("i : " + i);
            i++;
        }
        System.out.println(i);

            int count = 1;
        while (true) {
            System.out.println(count + ": Paul James");
            count++;

            if (count > 1000) {
                break;
            }
        }
        System.out.println("Loop Ended.");
    }
}
         */
        //Print number from 1 to 10



