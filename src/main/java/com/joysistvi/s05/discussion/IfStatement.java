package com.joysistvi.s05.discussion;

public class IfStatement {


    public static void main(String[] args) {

        // Program that identifies grades equivalent letter

        int grade = 95;

        String remark = "";

        if (grade >= 90) { //90 - 100
            remark = "A";
        } else if (grade >= 80){ // 80 - 89
            remark = "B";
        } else if (grade >= 75) { // 70 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }

        System.out.println("Remark:" + remark);




        //boolean isWeekend = true;
        //or boolean isWeekend = num > num2;


        /*
        int x = -100;
        String result = (x > 0) ? "Positive" : "Negative";

        System.out.println(result + " Number");

        String result = "";
        if (x < 0) {
            result = "Negative";
        } else {
            result = "Positive";
        }

        System.out.println(result + " Number");

         simple if
        int num = 50, num2 = 51;
        int x = 0;
        if (num > num2) {
            x = num;
        } else {
            x = num2;
        }
        System.out.println(x);   */
    }
}
