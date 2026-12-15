package com.joysistvi.s17.discussion;

import java.util.Scanner;

public class Main {

    enum Role {

        // Enum inside the class
        TRAINEE,
        TRAINER,
        ADMIN
    }

    public static void main(String[] args) {
        // Invoke an enum values

        // Loop through an enum
        //String word = "Java";
        //Role role = Role.TRAINEE;


        for (Role role : Role.values()) {
            System.out.println(role);
        }

        //for (Role.values())

        //System.out.println(Day.FRIDAY);
        //System.out.println(Role.TRAINEE);

        // AUTHENTICATION
        // AUTHORIZATION


        /*
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int role = scanner.nextInt();

        if(role == 1) {
            System.out.println(Role.TRAINEE);
            // TRAINEE Dashboard

        } else if (role == 2) {
            System.out.println(Role.ADMIN);
        } else if (role == 3) {
            System.out.println(Role.TRAINER);
        } else {
            System.out.println("Invalid credential");
        }

        switch (role) {
            case 1:
                System.out.println(Role.TRAINEE);
            case 2:
                System.out.println(Role.TRAINEE);
                System.out.println("Trainer/Trainee Dashboard");
                break;
            case 3:
                System.out.println(Role.ADMIN);
                break;
        }

         */
    }
}


