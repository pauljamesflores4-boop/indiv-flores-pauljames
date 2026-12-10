package com.joysistvi.s11.discussion;

import java.util.Scanner;

public class AtmMenuMethod {
    public static void main(String[] args) {
        // Situation:                                   Use
        // Display menu, header, or receipt             void
        // Print a message                              void
        // Compute a value                              return type
        // Check a condition (isEven)                   return boolean
        // check & get remark                           return String


        if(isEven(8)) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter grade: ");
        int grade = scanner.nextInt();
        String remark = getRemark(grade);

        System.out.println("Grade: " + grade) ;
        System.out.println("Remark " + remark);
    }

    static String getRemark(int grade) {
        String remark = "";

        if (grade >= 90) { // 90 - 100
            remark = "A";
        } else if (grade >= 80){ // 80 - 89
            remark = "B";
        } else if (grade >= 75) { // 75 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }
        return remark;
    }

    // boolean return type: the method gives back true or false
    static boolean isEven(int num) {
        // num % 2 == 0 is already true or false, so we can return it directly
        return num % 2 == 0;
    }

    static void displayAccess(){
        String role = "ADMIN";
        if (role.equalsIgnoreCase("ADMIN")){
            System.out.println("Full access: manage users and activities");
        } else {
            System.out.println("Limited access only.");
        }
    }

    static String getAccess() {
        String role = "";
        if (role.equalsIgnoreCase("ADMIN")){
            return "Full access: manage users and activities";
        } else {
            return "Limited access only.";
        }
    }

    static void displayMenu(String spring, double v) {
    System.out.println("*** ATM MENU ***");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("0. Exit");
    }

    static void displayReceipt (String buyer, double amount) {
        System.out.println("===========================");
        System.out.println("           Receipt         ");
        System.out.println("===========================");
        System.out.println("Buyer: " + buyer);
        System.out.println("Amount: " + amount);
        String access = getAccess();
        System.out.println("Access: " + access);
        System.out.println("===========================");

    }
    static void switchMenu() {
       // int choice = scanner.nextInt();
    }
}
