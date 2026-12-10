package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {

        // Guessing Game
        Scanner scanner = new Scanner(System.in);

        int secret = 3;
        int tries = 0;

        // FLAG Variable:
        boolean isCorrect = false;

        while (!isCorrect) {

            System.out.println("Guessing the number: ");
            int guess = scanner.nextInt();
            tries++;

            if (guess == secret) {
                isCorrect = true;
            } else if (guess <= secret) {
                System.out.println("Too Low! Try again.");
            } else {
                System.out.println("Too high! Try again.");
            }
        }
    }
}
