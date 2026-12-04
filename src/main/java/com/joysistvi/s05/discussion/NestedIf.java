package com.joysistvi.s05.discussion;

public class NestedIf {
    public static void main(String[] args) {

        //Validation
        //Guard Clause / Early Exit
        int grade = 90;

        String remark = "";

        //0 - 100
        if (grade >= 0 && grade <= 100) { //outer if
            //inner if
            if (grade >= 90) { //90 - 100
                remark = "A";
            } else if (grade > 80) { // 80 - 89
                remark = "B";
            } else if (grade >= 75) { // 70 - 79
                remark = "C";
            } else {
                remark = "F"; // 74 below
            }
            System.out.println("Remark:" + remark);
        } else {
            System.out.println("Invalid Age");
        }


    }
}
