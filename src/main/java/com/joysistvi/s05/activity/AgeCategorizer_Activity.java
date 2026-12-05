package com.joysistvi.s05.activity;

public class AgeCategorizer_Activity {

    public static void main(String[] args) {

        int age = 80;
        boolean hasSeniorId = false;

        System.out.println("=========================================");
        System.out.println("        AGE CATEGORIZER ACTIVITY         ");
        System.out.println("=========================================");

        // Validate age
        if (age < 0 || age > 100) {
            System.out.println("Invalid Age");
            System.out.println("=========================================");
            return;
        }

        String category;
        String discount = "";

        if (age <= 2) {
            category = "Baby";
        }
        else if (age <= 12) {
            category = "Child";
        }
        else if (age <= 19) {
            category = "Teenager";
        }
        else if (age <= 29) {
            category = "Young Adult";
        }
        else if (age <= 59) {
            category = "Adult";
        }
        else {
            category = "Senior";

        if (hasSeniorId) {
            discount = "20% Senior Discount";
        } else {
            discount = "No discount (Senior ID required)";
            }
        }

        System.out.println("Age      : " + age);
        System.out.println("Category : " + category);

        if (category.equals("Senior")) {
            System.out.println("Discount: " + discount);
        }
        System.out.println("=========================================");
    }
}