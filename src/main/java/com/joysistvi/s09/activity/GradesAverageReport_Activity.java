package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int studentCount = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjectCount = scanner.nextInt();
        scanner.nextLine();

        String[] subjects = new String[subjectCount];
        String[] studentNames = new String[studentCount];
        double[][] grades = new double[studentCount][subjectCount];
        double[] averages = new double[studentCount];

        System.out.println("\nEnter subject names:");
        for (int j = 0; j < subjectCount; j++) {
            System.out.print("Subject " + (j + 1) + ": ");
            subjects[j] = scanner.nextLine();
        }

        for (int i = 0; i < studentCount; i++) {
            System.out.print("\nName of Student " + (i + 1) + ": ");
            studentNames[i] = scanner.nextLine();

            System.out.println("Enter grades for each subject:");
            double total = 0;

            for (int j = 0; j < subjectCount; j++) {
                System.out.print(subjects[j] + ": ");
                grades[i][j] = scanner.nextDouble();
                total += grades[i][j];
            }

            averages[i] = total / subjectCount;
            scanner.nextLine();
        }

        int[] columnWidths = new int[subjectCount + 2];
        columnWidths[0] = "Student".length();
        columnWidths[subjectCount + 1] = "Average".length();

        for (int j = 0; j < subjectCount; j++) {
            columnWidths[j + 1] = subjects[j].length();
        }

        for (int i = 0; i < studentCount; i++) {
            columnWidths[0] = Math.max(columnWidths[0], studentNames[i].length());

            for (int j = 0; j < subjectCount; j++) {
                columnWidths[j + 1] = Math.max(
                        columnWidths[j + 1],
                        String.valueOf(grades[i][j]).replaceAll("\\.0$", "").length()
                );
            }

            columnWidths[subjectCount + 1] = Math.max(
                    columnWidths[subjectCount + 1],
                    String.format("%.2f", averages[i]).length()
            );
        }

        System.out.println("\nGrades Report");

        printBorder(columnWidths);

        System.out.print("|");
        printCell("Student", columnWidths[0]);

        for (int j = 0; j < subjectCount; j++) {
            printCell(subjects[j], columnWidths[j + 1]);
        }

        printCell("Average", columnWidths[subjectCount + 1]);
        System.out.println();

        printBorder(columnWidths);

        for (int i = 0; i < studentCount; i++) {
            System.out.print("|");
            printCell(studentNames[i], columnWidths[0]);

            for (int j = 0; j < subjectCount; j++) {
                String gradeText = String.valueOf(grades[i][j]);
                if (gradeText.endsWith(".0")) {
                    gradeText = gradeText.substring(0, gradeText.length() - 2);
                }
                printCell(gradeText, columnWidths[j + 1]);
            }

            printCell(String.format("%.2f", averages[i]),
                    columnWidths[subjectCount + 1]);
            System.out.println();
        }

        printBorder(columnWidths);

        scanner.close();
    }

    public static void printBorder(int[] columnWidths) {
        for (int width : columnWidths) {
            System.out.print("+" + "-".repeat(width + 2));
        }
        System.out.println("+");
    }

    public static void printCell(String value, int width) {
        System.out.printf(" %-"+ width + "s |", value);
    }
}