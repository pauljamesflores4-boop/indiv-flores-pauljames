package com.joysistvi.s03.activity;

public class DataType_Activity {
    public static void main(String[] args) {
        String StudentName = "Paul James Flores";
        char section = 'A';
        byte studentAge = 23;
        short YearLevel = 2;
        int EnrollmentCount = 1500;
        long WorldPopulation =  8000000000L;
        float BodyTemperature = 36.6f;
        double ExactPi = 3.14159265359;
        boolean Question = true;

        //display method
        System.out.println("=========================================");
        System.out.println("       JAVA DATA TYPES ACTIVITY          ");
        System.out.println("=========================================");
        System.out.println("Student Name (String)   : " + StudentName);
        System.out.println("Section (char)          : " + section);
        System.out.println("Student Age (byte)      : " + studentAge);
        System.out.println("Year Level (short)      : " + YearLevel);
        System.out.println("Enrollment Count (int)  : " + EnrollmentCount);
        System.out.println("World Population (long) : " + WorldPopulation);
        System.out.println("Body Temperature (float): " + BodyTemperature);
        System.out.println("Exact Pi (double)       : " + ExactPi);
        System.out.println("Is Java Fun? (boolean)  : " + Question);
        System.out.println("=========================================");
    }
}
