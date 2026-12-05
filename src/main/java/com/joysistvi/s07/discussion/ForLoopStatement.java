package com.joysistvi.s07.discussion;

public class ForLoopStatement {
    public static void main(String[] args) {

        //For Loop
        for (int i = 10; i >= 5; i--) {
            System.out.println(i);
        }

        for (int i = 0; i < 50; i++) {
            System.out.println(i + 1 +  ": Paul James");
        }


        int sum = 0;
        for (int i = 1; i < 11; i++) {
            sum += i;
        }
        System.out.println("Sum: " + sum);
    }
}

