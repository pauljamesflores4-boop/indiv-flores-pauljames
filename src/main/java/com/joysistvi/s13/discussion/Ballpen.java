
package com.joysistvi.s13.discussion;

public class Ballpen {

    // data hiding
    private String brand;
    private String color;
    private double pointSize;
    private double weightInGrams;
    private String schoolName = "JoysisTVI";

    // default constructor
    public Ballpen(String brand, String color, double pointSize, double weightInGrams)
    {
        this.brand = brand;
        this.color = color;
        this.pointSize = pointSize;
        this.weightInGrams = weightInGrams;
    }
    // Overloading constructor
    public Ballpen(String brand, String color, double pointSize)
    {
        this.brand = brand;
        this.color = color;
        this.pointSize = pointSize;
        this.weightInGrams = weightInGrams;
    }


    // setter/mutator methods for brand
    public void setBrand(String brand) {
        this.brand = brand;
    }
    // getter/accessor method for brand
    public String getBrand() {
        return brand;
    }

    // SETTER
    public void setColor(String color) {
        this.color = color;
    }

    public void setPointSize(double pointSize) {
        this.pointSize = pointSize;
    }

    public void setWeightInGrams(double weightInGrams) {
        this.weightInGrams = weightInGrams;
    }

// GETTER METHODS

    public String getColor() {
        return color;
    }

    public double getPointSize() {
        return pointSize;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    @Override
    public String toString() {
        return "Brand: " + brand + "\n"
                + "Color: " + color + "\n"
                + "Point Size" + pointSize + "\n"
                + "Weight in Grams: " + weightInGrams;
    }

}
