package com.joysistvi.s10.discussion;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {
       /* Scanner scanner = new Scanner(System.in);

        String registeredEmail = "Pauljames75";
        String registeredPassword = "1234";

        int attempts = 0;
        int maxAttempts = 3;
        boolean loggedIn = false;

        while (attempts < maxAttempts && !loggedIn) {

            System.out.println("=== LOGIN ===");

            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {

                System.out.println("Login successful: Welcome to CodeGo");
                loggedIn = true;

            } else {

                attempts++;

                if (attempts < maxAttempts) {
                    System.out.println("Invalid email or password. Please try again.");
                    System.out.println("Attempts remaining: " + (maxAttempts - attempts));
                } else {
                    System.out.println("Maximum attempts reached. Account locked.");
                }
            }
        }
        scanner.close();
        */
        Scanner scanner = new Scanner(System.in);

        String access;
        while(true) {
            System.out.print("Enter role (ADMIN/TRAINER/TRAINEE): ");
            String role = scanner.nextLine().trim();

            // toUpperCase() converts the input to ALL CAPS first

            if (role.equalsIgnoreCase("ADMIN")) {
                access = "Full access: manage users and activity";
                break;
            } else if (role.equalsIgnoreCase("TRAINER")) {
                access = "Can record activities";
                break;
            } else if (role.equalsIgnoreCase("TRAINEE")){
                access = "Can view own submitted activity and check result";
                break;
            } else {
                System.out.println("Invalid Input. Please enter a valid role\n") ;
            }
        }

        System.out.println(access);
    }
}