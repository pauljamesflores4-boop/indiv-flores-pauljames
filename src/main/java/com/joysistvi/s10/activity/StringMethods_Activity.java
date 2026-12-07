package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String text = "CodeGo Java Programming";

        System.out.println("contains(): " + text.contains("Java"));

        System.out.println("endsWith(): " + text.endsWith("Programming"));

        System.out.println("startsWith(): " + text.startsWith("CodeGo"));

        System.out.println("indexOf(): " + text.indexOf("Java"));

        String spacedText = "  CodeGo Java Programming  ";
        System.out.println("trim(): " + spacedText.trim());

        System.out.println("replace(): " + text.replace("Java", "C++"));

        char[] characters = "CodeGo".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(characters));

        System.out.println("valueOf(): " + String.valueOf(42));

    }
}