package com.joysistvi.s03.discussion;

public class UnaryOperator {
    public static void main(String[] args) {
        //negating an expression
        int x = 10;

        System.out.println(-x);

        //inverting the value of a boolean
        boolean isActive = true;

        System.out.println(!isActive);

        //incrementing/decrementing a value by one
        int num = 10;

        System.out.println(++num); //11
        System.out.println(--num); //10

        //Pre/post
        System.out.println(num++); //10
        System.out.println(num); // 11


        //

    }
}