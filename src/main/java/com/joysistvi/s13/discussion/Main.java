package com.joysistvi.s13.discussion;

public class Main {
    public static void main(String[] args) {
        Ballpen ballpen = new Ballpen("Pilot", "Blue", 8.5, 15);
        System.out.println(ballpen.getBrand());
        Ballpen ballpen2 = new Ballpen("GelPen", "Black", 0.8);
        System.out.println(ballpen2);
        /*
        ballpen.setBrand("Pilot");
        ballpen.setColor("Black");
        ballpen.setPointSize(0.5);
        ballpen.setWeightInGrams(10.5);

        // Getter Methods
        System.out.println("Brand: " + ballpen.getBrand());
        System.out.println("Color: " + ballpen.getColor());
        System.out.println("Point Size: " + ballpen.getPointSize());
        System.out.println("Weight: " + ballpen.getWeightInGrams());


        //ballpen.getBrand()

         */

    }
}
