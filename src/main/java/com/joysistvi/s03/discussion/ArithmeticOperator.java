package com.joysistvi.s03.discussion;

public class ArithmeticOperator {
    public static void main(String[] args) {
        // + - * / %
        // concat
        int x = 20;
        int y = 45;
        int sum = x + y; // To store value

        /*
        System.out.println("The sum of the 2 numbers is " + sum);
        //or
        System.out.println("The sum of the 2 number is " + (x + y));

        System.out.println(x + y);
        System.out.println(x - y);
        System.out.println(x * y);
        System.out.println(y / x);
        System.out.println(y % x);
*/

        //Print Formatted
        /*
            %s -> String
            %d -> Integer
            %f -> Floating-point
        */

        String name = "Winter";
        int age = 23;
        float grade = 30.7667565f;

        System.out.printf("Hi %s, age %d, grade: %.5f\n", name, age, grade);
    }
}
