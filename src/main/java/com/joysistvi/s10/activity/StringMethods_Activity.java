package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String text = "It's more fun in the Philippines";

        System.out.println("contains(): " + text.contains("fun"));

        System.out.println("endsWith(): " + text.endsWith("Philippines"));

        System.out.println("startsWith(): " + text.startsWith("It's"));

        System.out.println("indexOf(): " + text.indexOf("fun"));

        String Text = "  It's more fun in the Philippines  ";
        System.out.println("trim(): " + Text.trim());

        String newText = text.replace("the Philippines", "Java");
        System.out.println("replace(): " + newText);

        char[] characters = "Java".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(characters));

        System.out.println("valueOf(): " + String.valueOf(42));
        String word = new String("Java");
    }
}