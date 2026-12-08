package com.joysistvi.s06.activity;

import java.util.Scanner;

public class GlobeUSSD_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String ussdCode;
        System.out.println("Dial *143# to access Globe Services");

        do {
            System.out.print("Enter USSD Code: ");
            ussdCode = input.nextLine();

            if (!ussdCode.equals("*143#")) {
                System.out.println("Invalid USSD Code. Please try again.");
            }

        } while (!ussdCode.equals("*143#"));
        System.out.println("\n        * Load Registration *");
        System.out.println("    [1] Go+");
        System.out.println("    [2] Go");
        System.out.println("    [3] GoEXTRA");
        System.out.println("    [4] UNLI 5G");
        System.out.println("    [5] ALLNET");
        System.out.print("Enter a choice: ");

        int mainChoice = input.nextInt();
        String promoName = "";
        String promoDetails = "";

        switch (mainChoice) {
            case 1:
                System.out.println("\n        *** Go+ Promos ***");
                System.out.println("    [1] Go+99");
                System.out.println("    [2] Go+129");
                System.out.println("    [3] Go+149");
                System.out.print("Enter a choice: ");
                int goPlusChoice = input.nextInt();
                switch (goPlusChoice) {
                    case 1:
                        promoName = "Go+99";
                        promoDetails = "Get 8 GB for all sites + 8GB";
                        break;
                    case 2:
                        promoName = "Go+129";
                        promoDetails = "Get 8 GB for all sites + 8GB";
                        break;
                    case 3:
                        promoName = "Go+149";
                        promoDetails = "Get 8 GB for all sites + 8GB";
                        break;
                    default:
                        System.out.println("Invalid promo choice.");
                }
                break;

            case 2:
                System.out.println("\n        *** Go Promos ***");
                System.out.println("    [1] Go50");
                System.out.println("    [2] Go90");
                System.out.println("    [3] Go120");
                System.out.print("Enter a choice: ");

                int goChoice = input.nextInt();

                switch (goChoice) {
                    case 1:
                        promoName = "Go50";
                        promoDetails = "Get data with Go50";
                        break;
                    case 2:
                        promoName = "Go90";
                        promoDetails = "Get data with Go90";
                        break;
                    case 3:
                        promoName = "Go120";
                        promoDetails = "Get data with Go120";
                        break;
                    default:
                        System.out.println("Invalid promo choice.");
                }
                break;

            case 3:
                System.out.println("\n        *** GoEXTRA Promos ***");
                System.out.println("    [1] GoEXTRA99");
                System.out.println("    [2] GoEXTRA129");
                System.out.println("    [3] GoEXTRA149");
                System.out.print("Enter a choice: ");

                int extraChoice = input.nextInt();

                switch (extraChoice) {
                    case 1:
                        promoName = "GoEXTRA99";
                        promoDetails = "Get data with GoEXTRA99";
                        break;
                    case 2:
                        promoName = "GoEXTRA129";
                        promoDetails = "Get data with GoEXTRA129";
                        break;
                    case 3:
                        promoName = "GoEXTRA149";
                        promoDetails = "Get data with GoEXTRA149";
                        break;
                    default:
                        System.out.println("Invalid promo choice.");
                }
                break;

            case 4:
                System.out.println("\n        *** UNLI 5G Promos ***");
                System.out.println("    [1] UNLI 5G 99");
                System.out.println("    [2] UNLI 5G 149");
                System.out.println("    [3] UNLI 5G 199");
                System.out.print("Enter a choice: ");

                int unliChoice = input.nextInt();

                switch (unliChoice) {
                    case 1:
                        promoName = "UNLI 5G 99";
                        promoDetails = "Get unlimited 5G with UNLI 5G 99";
                        break;
                    case 2:
                        promoName = "UNLI 5G 149";
                        promoDetails = "Get unlimited 5G with UNLI 5G 149";
                        break;
                    case 3:
                        promoName = "UNLI 5G 199";
                        promoDetails = "Get unlimited 5G with UNLI 5G 199";
                        break;
                    default:
                        System.out.println("Invalid promo choice.");
                }
                break;

            case 5:
                System.out.println("\n        *** ALLNET Promos ***");
                System.out.println("    [1] ALLNET99");
                System.out.println("    [2] ALLNET149");
                System.out.println("    [3] ALLNET199");
                System.out.print("Enter a choice: ");

                int allnetChoice = input.nextInt();

                switch (allnetChoice) {
                    case 1:
                        promoName = "ALLNET99";
                        promoDetails = "Get data and calls with ALLNET99";
                        break;
                    case 2:
                        promoName = "ALLNET149";
                        promoDetails = "Get data and calls with ALLNET149";
                        break;
                    case 3:
                        promoName = "ALLNET199";
                        promoDetails = "Get data and calls with ALLNET199";
                        break;
                    default:
                        System.out.println("Invalid promo choice.");
                }
                break;

            default:
                System.out.println("Invalid main menu choice.");
        }

        if (!promoName.isEmpty()) {
            System.out.println("\n        *** " + promoName + " Promo ***");
            System.out.println("-> " + promoDetails);
            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");
            System.out.print("Enter a choice: ");

            int actionChoice = input.nextInt();
            switch (actionChoice) {
                case 1:
                    System.out.println("\nYou are now subscribed to " + promoName);
                    break;

                case 2:
                    System.out.println("Thank you for using Globe Services.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}