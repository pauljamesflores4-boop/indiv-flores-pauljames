package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class DoWhileLoopStatement {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice;
        do {
            System.out.println("*** ATM MENU ***");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("0. Exit");

            System.out.print("Enter you choice: ");
            choice = scanner.nextInt();

            String message = switch (choice) {
                case 1 -> "Check balance selected";
                case 2 -> "Withdraw selected";
                case 3 -> "Deposit selected";
                case 0 -> "Exiting.... Thank You.";
                default -> "Invalid Option";
            };
            System.out.println(message);
        } while (choice != 0);
    }
}



       /*
        int i = 1;

        do {
            System.out.println(i);
            i++;
        } while (i <= 10);

        System.out.println("Do while loop ends.");
    }
}

    */
