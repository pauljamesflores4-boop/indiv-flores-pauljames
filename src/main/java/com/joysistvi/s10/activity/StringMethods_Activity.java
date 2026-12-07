package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String text = "It's more fun in the Philippines";

        String newText = text.replace("the Philippines", "Java");

        System.out.println("Original: " + text);
        System.out.println("Modified: " + newText);

    }
}