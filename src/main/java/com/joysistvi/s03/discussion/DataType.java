package com.joysistvi.s03.discussion;

public class DataType {
    public static void main(String[] args) {
        boolean isActive = false;
        char middleInitial = 'V';
        byte num = 100;
        short num2 = 200;
        int num3 = 10_000_000;
        long num4 = 10_000_0000000L;
        float price = 10.56456f;
        double price2 = 69.456454556454;
        String firstName = "Paul James";
        String lastName = "Flores";

        System.out.println(isActive);

        System.out.println("Full Name: " + lastName + ", " +
                firstName + " " + middleInitial + '.');
    }
}
