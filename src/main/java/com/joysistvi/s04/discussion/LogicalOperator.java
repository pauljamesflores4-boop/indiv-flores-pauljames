package com.joysistvi.s04.discussion;

public class LogicalOperator {
    public static void main(String[] args) {
        int x = 10;
        int y = 20;

        int num = 50;
        int num2 = 100;

        // AND
        System.out.println(x < y && num > num2);
        // OR
        System.out.println(x < y || num > num2); //compound cond statement

        /* && AND
            1st         2nd         Result
            T           T           T
            T           F           F
            F           T           F
            F           F           F
         */

        /*
            1st         2nd         Result
            T           T           T
            T           F           T
            F           T           T
            F           F           F
         */
    }
}
