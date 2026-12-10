package com.joysistvi.s05.discussion;

public class IfStatement {

    public static void main(String[] args) {

        // Program that identifies if the grade is
        int grade = 105;

        String remark = "";

            // inner if
            if (grade >= 90) {
                remark = "A";
            } else if (grade >= 80) {
                remark = "B";
            } else if (grade >= 75) {
                remark = "C";
            } else {
                remark = "F";
            }
            System.out.println("Remark: " + remark);
        }
            // Identify if the number is positive or negative
          /*  int x = -100;
            //String result = (x > 0) ? "Positive" : "Negative";

            //System.out.println(result + " Number");

            String result = "";
            if (x > 0) {
                result = "Positive";
            } else {
                result = "Negative";
            }
            System.out.println(result);

            // Find the maximum of two numbers

            int num = 50, num2 = 24;
            int x1 = 0;
            if (num > num2) {
                x1 = num;
            } else {
                x1 = num2;
            }
            System.out.println(x);

           */


        }


/*
    Find the Maximum of two numbers
    int num = 50, num2 = 24;

    int max = (num > num2) ? num : num2;
    System.out.println(max);
 */