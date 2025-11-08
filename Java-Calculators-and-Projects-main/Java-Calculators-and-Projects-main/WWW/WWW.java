package com.company;
// Christopher Torres - CS 401 - Tuesday-Thursday at 1:00 PM

//I used multiple if loops based on user input to decide the prices.
// However, I realize I have the entire code for the purchasing process within each option for prices.
// I could have used price as the variable within the code instead of having it copied multiple times.
//It should work. It's just inefficient.

import java.util.Scanner;
import java.util.Random;

public class WWW {
    private static boolean challenge = true;
    private static boolean correct = false;
    private static boolean change = false;
    private static boolean ordering = true;
    private static boolean help = false;


    public static void main(String[] args) {
        System.out.println("\n" + "Welcome to Weasleys' Wizard Wheezes in Hogsmeade!");

        boolean store = true;
        while (store) {
            Scanner sc = new Scanner(System.in);

            int pp = 0, ee = 0, twr = 0, twa = 0, ee1 = ee % 3, ee3 = ee / 3;
            int total = 0;
            boolean open = true;
            help = false;


            while (open) {

                System.out.print("Are there any witches or wizards that need our help? (Y/N): ");
                String response = sc.nextLine().trim().toUpperCase();

                if (response.equals("Y")) {
                    help = true;
                } else if (response.equals("N")) {
                    help = false;
                } else {
                    System.out.println("Please enter a valid response: ");
                }

                while (help) {
                    System.out.println("\n" + "Here is our price list: \n" + "Pygmy Puffs (each)               290 knuts\n" + "Extendable Ears (each)            60 Knuts\n" +
                            "Extendable Ears (bag of three)   160 Knuts\n" + "Trick Wand (regular)            1479 Knuts\n" + "Trick Wand (autographed)        2465 Knuts\n");
                    System.out.println("Would you like to answer a trivia question for a potential discount?\n" + "      (If answered correctly, you will receive discounted prices.)\n" + "      (If answered incorrectly, you will receive a 10% price increase on your final bill.)");

                    System.out.print("Do you accept the challenge? (Y/N): ");
                    String accept = sc.nextLine().trim().toUpperCase();


                    if (accept.equals("Y")) {
                        challenge = true;

                        while (challenge) {
                            Random question = new Random();
                            int choice = question.nextInt(3);


                            System.out.println("You have accepted the challenge!\n" + "Please answer the following question:\n");
                            switch (choice) {
                                case 0:
                                    System.out.println("What position does Harry play on his Quidditch team? \n" +
                                            "\tA) Seeker\n" + "\tB) Keeper\n" + "\tC) Chaser\n" + "\tD) Bludger");
                                    System.out.print("Answer: ");
                                    String answer = sc.nextLine().trim().toUpperCase();
                                    if (answer.equals("A")) {
                                        correct = true;
                                        break;
                                    } else {
                                        correct = false;
                                        break;
                                    }
                                case 1:
                                    System.out.println("What is Harry's Patronus?\n" +
                                            "\tA) Stag\n" + "\tB) Unicorn\n" + "\tC) Owl\n" + "\tD) Rabbit");
                                    System.out.print("Answer: ");
                                    answer = sc.nextLine().trim().toUpperCase();
                                    if (answer.equals("A")) {
                                        correct = true;
                                        break;
                                    } else {
                                        correct = false;
                                        break;
                                    }
                                case 2:
                                    System.out.println("Which is not a method of transport for wizards?\n" +
                                            "\tA) Apparition\n" + "\tB) Aparecium\n" + "\tC) A Portkey\n" + "\tD) Floo Powder");
                                    System.out.print("Answer: ");
                                    answer = sc.nextLine().trim().toUpperCase();
                                    if (answer.equals("B")) {
                                        correct = true;
                                        break;
                                    } else {
                                        correct = false;
                                        break;
                                    }
                                case 3:
                                    System.out.println("Who dies in the third Tri-Wizard Tournament task?" + "\n" +
                                            "\tA) Viktor Krum\n" + "\tB) Madame Maxime\n" + "\tC) Fleur Delacour\n" + "\tD) Cedric Diggory");
                                    System.out.print("Answer: ");
                                    answer = sc.nextLine().trim().toUpperCase();
                                    if (answer.equals("D")) {
                                        correct = true;
                                        break;
                                    } else {
                                        correct = false;
                                        break;
                                    }
                            }
                            challenge = false;
                        }

                        if (correct) {
                            System.out.println("Congratulations! You answered the question correctly and the new prices are reflected below: " +
                                    "Pygmy Puffs (each)               261 knuts\n" + "Extendable Ears (each)            50 Knuts\n" +
                                    "Extendable Ears (bag of three)   140 Knuts\n" + "Trick Wand (regular)            1479 Knuts\n" + "Trick Wand (autographed)        1479 Knuts\n");
                            ordering = true;
                            while (ordering) {
                                System.out.println("Please choose an option: \n" + "\t1) Update Pygmy Puffs Order\n" + "\t2) Update Extendable Ears Order\n" + "\t3) Update Trick Wands Order\n" + "\t4) Show price list\n" + "\t5) Check out");
                                int option = sc.nextInt();
                                if (option >= 1 && option <= 5) {
                                    switch (option) {
                                        case 1:
                                            System.out.println("Here is your current order: \n" + pp + " Pygmy Puffs ordered");
                                            System.out.print("How many Pygmy Puffs would you like for 261 Knuts each? ");
                                            pp += sc.nextInt();
                                            break;
                                        case 2:
                                            System.out.println("Here is your current order: \n" + ee + " Extendable Ears ordered");
                                            System.out.println("How many Extendable Ears would you like for: \n" + "\t50 Knuts each\n" +
                                                    "\t140 knuts per bag of three\n" + "(Please indicate only the total number you would like)");
                                            ee += sc.nextInt();
                                            break;
                                        case 3:
                                            System.out.println("Here is your current order: \n" + "\t" + twr + " Regular Trick Wands ordered\n" + "\t" + twa + " Autographed Trick Wands ordered");
                                            System.out.println("\nHow many regular Trick Wands would you like for 1479 Knuts each?\n" + "\tNote: Since you answered the question correctly your cost for a\n" +
                                                    "\tregular or autographed trick wand is the same.  Keep this in mind when ordering.");
                                            twr += sc.nextInt();
                                            System.out.print("How many autographed Trick Wands would you like for 1479 Knuts each? ");
                                            twa += sc.nextInt();
                                            break;
                                        case 4:
                                            System.out.println("Congratulations! You answered the question correctly and the new prices are reflected below: " +
                                                    "Pygmy Puffs (each)               261 knuts\n" + "Extendable Ears (each)            50 Knuts\n" +
                                                    "Extendable Ears (bag of three)   140 Knuts\n" + "Trick Wand (regular)            1479 Knuts\n" + "Trick Wand (autographed)        1479 Knuts\n");
                                            break;
                                        case 5:
                                            ee1 = ee % 3;
                                            ee3 = ee / 3;
                                            int ppc = pp * 261, ee1c = ee1 * 50, ee3c = ee3 * 140, twrc = twr * 1479, twac = twa * 1479;
                                            int totalBill = ppc + ee1c + ee3c + twrc + twac;
                                            double pps = ppc * .1, ee1s = ee1c * .17, ee3s = ee3c * .125, twas = twac * .4;
                                            double savings = pps + ee1s + ee3s + twas;


                                            System.out.println("Here is your subtotal:");
                                            if (pp > 0) {
                                                System.out.println(pp + " Pygmy Puffs at 261 Knuts each:             " + ppc + "\tSaved: " + Math.round(pps));
                                            }
                                            if (ee3 > 0) {
                                                System.out.println(ee3 + " bags of Extendable Ears at 140 Knuts each: " + ee3c + "\tSaved: " + Math.round(ee3s));
                                            }
                                            if (ee1 > 0) {
                                                System.out.println(ee1 + " Extendable Ears at 50 Knuts each:          " + ee1c + "\t    Saved: " + Math.round(ee1s));
                                            }
                                            if (twr > 0) {
                                                System.out.println(twr + " regular Trick Wands at 1479 Knuts each:    " + twrc + "\tSaved: 0");
                                            }
                                            if (twa > 0) {
                                                System.out.println(twa + " autographed Trick Wands at 1479 Knuts ea.: " + twac + "\tSaved: " + Math.round(twas));
                                            }

                                            System.out.println("Savings: " + Math.round(savings) + " Knuts" + "\n" + "Total: " + totalBill + " Knuts");
                                            ordering = false;
                                            break;
                                    }
                                } else {
                                    System.out.println("Please enter a valid option.");
                                }
                            }

                            System.out.println("\n" + "Please enter a payment amount in the following format:\n" + "\t<amount><space><currency>\n" + "\t\tWhere <amount> = an integer\n" +
                                    "\t\tWhere <space> = a blank space\n" + "\t\tWhere <currency> = {Knuts, Sickles, Galleons}\n" + "\tYou may enter as many times as you like. Each entry will be added to your total until sufficient funds have been obtained." + "\n" + "Recall the currency exchange:\n" + "\t\t29 Knuts = 1 Sickle\n" + "\t\t493 Knuts = 17 Sickles = 1 Galleon\n");


                            while (!change) {
                                int ppc = pp * 261, ee1c = ee1 * 50, ee3c = ee3 * 140, twrc = twr * 1479, twac = twa * 1479;
                                int totalBill = ppc + ee1c + ee3c + twrc + twac;
                                int amountDue = totalBill - total;
                                System.out.print("Payment: ");
                                int amount = sc.nextInt();
                                String currency = sc.next().toLowerCase().trim();
                                switch (currency) {
                                    case "knuts":
                                        total += amount;
                                        amountDue = totalBill - total;
                                        System.out.println("\tYou have added " + amount + " Knuts to your total\n" + "\tYou owe " + amountDue + " Knuts");
                                        break;
                                    case "sickles":
                                        total += (amount * 29);
                                        amountDue = totalBill - total;
                                        System.out.println("\tYou have added " + amount + " Knuts to your total\n" + "\tYou owe " + amountDue + " Knuts");
                                        break;
                                    case "galleons":
                                        total += (amount * 493);
                                        amountDue = totalBill - total;
                                        System.out.println("\tYou have added " + amount + " Knuts to your total\n" + "\tYou owe " + amountDue + " Knuts");
                                        break;
                                    default:
                                        System.out.println("Please enter a valid response.");
                                        break;
                                }

                                if (total < totalBill) {
                                    System.out.println("Amount due: " + amountDue + " Knuts");
                                    change = false;
                                } else if (total > totalBill) {
                                    int changeDue = Math.abs(amountDue);
                                    int galleonsDue = changeDue / (29 * 17);
                                    int sicklesDue = (changeDue % (29 * 17)) / (29);
                                    int knutsDue = (changeDue % (29 * 17)) % 29;

                                    System.out.println("Change due: \n" + galleonsDue + "\tGalleons\n" + sicklesDue + "\tSickles\n" + knutsDue + "\tKnuts");
                                    System.out.println("\n" + "Thank you for shopping at Weasleys' Wizard Wheezes in Hogsmeade!" + "\n");
                                    change = true;
                                    help = false;
                                } else {
                                    System.out.println("No change due!");
                                    System.out.println("\n" + "Thank you for shopping at Weasleys' Wizard Wheezes in Hogsmeade!" + "\n");
                                    change = true;
                                    help = false;
                                }
                            }
                        }
                        if (!correct) {
                            System.out.println("Unfortunately, you answered the question incorrectly.\n" + "A 10% surcharge will be applied to your final purchase.");
                            challenge = false;
                            ordering = true;
                            while (ordering) {
                                System.out.println("Please choose an option: \n" + "\t1) Update Pygmy Puffs Order\n" + "\t2) Update Extendable Ears Order\n" + "\t3) Update Trick Wands Order\n" + "\t4) Show price list\n" + "\t5) Check out");
                                int option = sc.nextInt();
                                switch (option) {
                                    case 1:
                                        System.out.println("Here is your current order: \n" + pp + " Pygmy Puffs ordered");
                                        System.out.print("How many Pygmy Puffs would you like for 290 Knuts each? ");
                                        pp += sc.nextInt();
                                        break;
                                    case 2:
                                        System.out.println("Here is your current order: \n" + ee + " Extendable Ears ordered");
                                        System.out.println("How many Extendable Ears would you like for: \n" + "\t60 Knuts each\n" +
                                                "\t160 knuts per bag of three\n" + "(Please indicate only the total number you would like)");
                                        ee += sc.nextInt();
                                        break;
                                    case 3:
                                        System.out.println("Here is your current order: \n" + twr + " Regular Trick Wands ordered\n" + twa + "Autographed Trick Wands ordered");
                                        System.out.print("How many regular Trick Wands would you like for 1479 Knuts each? ");
                                        twr += sc.nextInt();
                                        System.out.print("How many autographed Trick Wands would you like for 2465 Knuts each? ");
                                        twa += sc.nextInt();
                                        break;
                                    case 4:
                                        System.out.println("\n" + "Here is our price list: \n" + "Pygmy Puffs (each)               290 knuts\n" + "Extendable Ears (each)            60 Knuts\n" +
                                                "Extendable Ears (bag of three)   160 Knuts\n" + "Trick Wand (regular)            1479 Knuts\n" + "Trick Wand (autographed)        2465 Knuts\n");
                                        break;
                                    case 5:
                                        int ppc = pp * 261, ee1c = ee1 * 50, ee3c = ee3 * 140, twrc = twr * 1479, twac = twa * 1479;
                                        int ppfc = pp * 290, ee1fc = ee1 * 60, ee3fc = ee3 * 160, twrfc = twr * 1479, twafc = twa * 2465;
                                        double totalBillFC = ppfc + ee1fc + ee3fc + twrfc + twafc;
                                        double surcharge = 1.1, totalBillP = totalBillFC * surcharge;

                                        System.out.println("Here is your subtotal:");
                                        if (pp > 0) {
                                            System.out.println(pp + " Pygmy Puffs at 290 Knuts each:            " + ppc);
                                        }
                                        if (ee3 > 0) {
                                            System.out.println(ee3 + "bags of Extendable Ears at 160 Knuts each: " + ee3c);
                                        }
                                        if (ee1 > 0) {
                                            System.out.println(ee1 + "Extendable Ears at 60 Knuts each:          " + ee1c);
                                        }
                                        if (twr > 0) {
                                            System.out.println(twr + "regular Trick Wands at 1479 Knuts each:    " + twrc);
                                        }
                                        if (twa > 0) {
                                            System.out.println(twa + "autographed Trick Wands at 2465 Knuts ea.: " + twac);
                                        }
                                        System.out.println("Total:                                      " + Math.round(totalBillFC) + " Knuts");
                                        System.out.println("Total including surcharge:                  " + Math.round(totalBillP) + " Knuts");
                                        ordering = false;
                                        break;
                                    default:
                                        System.out.println("Please enter a valid response.");
                                        break;
                                }
                            }
                            System.out.println("\n" + "Please enter a payment amount in the following format:\n" + "\t<amount><space><currency>\n" + "\t\tWhere <amount> = an integer\n" +
                                    "\t\tWhere <space> = a blank space\n" + "\t\tWhere <currency> = {Knuts, Sickles, Galleons}\n" + "\tYou may enter as many times as you like. Each entry will be added to your total until sufficient funds have been obtained." + "\n" + "Recall the currency exchange:\n" + "\t\t29 Knuts = 1 Sickle\n" + "\t\t493 Knuts = 17 Sickles = 1 Galleon\n");
                            change = false;

                            while (!change) {
                                int ppfc = pp * 290, ee1fc = ee1 * 60, ee3fc = ee3 * 160, twrfc = twr * 1479, twafc = twa * 2465;
                                double totalBillFC = ppfc + ee1fc + ee3fc + twrfc + twafc;
                                double surcharge = 1.1, totalBillP = totalBillFC * surcharge;

                                System.out.print("Payment: ");
                                int amount = sc.nextInt();
                                String currency = sc.next().toLowerCase().trim();

                                double amountDue = Math.round(totalBillP) - total;

                                switch (currency) {
                                    case "knuts":
                                        total += amount;
                                        amountDue = Math.round(totalBillP) - total;
                                        System.out.println("\tYou have added " + amount + " Knuts to your total\n" + "\tYou owe " + Math.round(amountDue) + " Knuts");
                                        break;
                                    case "sickles":
                                        total += (amount * 29);
                                        amountDue = Math.round(totalBillP) - total;
                                        System.out.println("\tYou have added " + amount + " Knuts to your total\n" + "\tYou owe " + Math.round(amountDue) + " Knuts");
                                        break;
                                    case "galleons":
                                        total += (amount * 29 * 17);
                                        amountDue = Math.round(totalBillP) - total;
                                        System.out.println("\tYou have added " + amount + " Knuts to your total\n" + "\tYou owe " + Math.round(amountDue) + " Knuts");
                                        break;
                                    default:
                                        System.out.println("Please enter a valid response.");
                                        break;
                                }

                                if (total < totalBillP) {
                                    System.out.println("Amount due: " + amountDue + " Knuts");
                                    change = false;
                                } else if (total > totalBillP) {
                                    double changeDue = Math.round(amountDue);
                                    double galleonsDue = Math.abs(changeDue) / (29 * 17);
                                    double sicklesDue = (Math.abs(changeDue) % (29 * 17)) / (29);
                                    double knutsDue = (Math.abs(changeDue) % (29 * 17)) % 29;

                                    System.out.println("Change due: \n" + Math.round(galleonsDue) + "\tGalleons\n" + Math.round(sicklesDue) + "\tSickles\n" + Math.round(knutsDue) + "\tKnuts");
                                    System.out.println("\n" + "Thank you for shopping at Weasleys' Wizard Wheezes in Hogsmeade!" + "\n");
                                    change = true;
                                } else {
                                    System.out.println("No change due!");
                                    System.out.println("\n" + "Thank you for shopping at Weasleys' Wizard Wheezes in Hogsmeade!" + "\n");
                                    change = true;
                                }
                            }
                        }
                    } else if (accept.equals("N")) {
                        ordering = true;
                        while (ordering) {
                            System.out.println("Please choose an option: \n" + "\t1) Update Pygmy Puffs Order\n" + "\t2) Update Extendable Ears Order\n" + "\t3) Update Trick Wands Order\n" + "\t4) Show price list\n" + "\t5) Check out");
                            int option = sc.nextInt();
                            switch (option) {
                                case 1:
                                    System.out.println("Here is your current order: \n" + pp + " Pygmy Puffs ordered");
                                    System.out.print("How many Pygmy Puffs would you like for 290 Knuts each? ");
                                    pp += sc.nextInt();
                                    break;
                                case 2:
                                    System.out.println("Here is your current order: \n" + ee + " Extendable Ears ordered");
                                    System.out.println("How many Extendable Ears would you like for: \n" + "\t60 Knuts each\n" +
                                            "\t160 knuts per bag of three\n" + "(Please indicate only the total number you would like)");
                                    ee += sc.nextInt();
                                    break;
                                case 3:
                                    System.out.println("Here is your current order: \n" + twr + " Regular Trick Wands ordered\n" + twa + " Autographed Trick Wands ordered");
                                    System.out.print("How many regular Trick Wands would you like for 1479 Knuts each? ");
                                    twr += sc.nextInt();
                                    System.out.print("How many autographed Trick Wands would you like for 2465 Knuts each? ");
                                    twa += sc.nextInt();
                                    break;
                                case 4:
                                    System.out.println("\n" + "Here is our price list: \n" + "Pygmy Puffs (each)               290 knuts\n" + "Extendable Ears (each)            60 Knuts\n" +
                                            "Extendable Ears (bag of three)   160 Knuts\n" + "Trick Wand (regular)            1479 Knuts\n" + "Trick Wand (autographed)        2465 Knuts\n");
                                    break;
                                case 5:
                                    ee1 = ee % 3;
                                    ee3 = ee / 3;
                                    int ppc = pp * 261, ee1c = ee1 * 50, ee3c = ee3 * 140, twrc = twr * 1479, twac = twa * 1479;
                                    int ppfc = pp * 290, ee1fc = ee1 * 60, ee3fc = ee3 * 160, twrfc = twr * 1479, twafc = twa * 2465;
                                    int totalBillFC = ppfc + ee1fc + ee3fc + twrfc + twafc;

                                    System.out.println("Here is your subtotal:");
                                    if (pp > 0) {
                                        System.out.println(pp + " Pygmy Puffs at 290 Knuts each:              " + ppc);
                                    }
                                    if (ee3 > 0) {
                                        System.out.println(ee3 + " bags of Extendable Ears at 160 Knuts each: " + ee3c);
                                    }
                                    if (ee1 > 0) {
                                        System.out.println(ee1 + " Extendable Ears at 60 Knuts each:          " + ee1c);
                                    }
                                    if (twr > 0) {
                                        System.out.println(twr + " regular Trick Wands at 1479 Knuts each:    " + twrc);
                                    }
                                    if (twa > 0) {
                                        System.out.println(twa + " autographed Trick Wands at 2465 Knuts ea.: " + twac);
                                    }
                                    System.out.println("Total:                                        " + totalBillFC + " Knuts");
                                    ordering = false;
                                    break;
                                default:
                                    System.out.println("Please enter a valid response.");
                                    break;
                            }
                        }
                        System.out.println("\n" + "Please enter a payment amount in the following format:\n" + "\t<amount><space><currency>\n" + "\t\tWhere <amount> = an integer\n" +
                                "\t\tWhere <space> = a blank space\n" + "\t\tWhere <currency> = {Knuts, Sickles, Galleons}\n" + "\tYou may enter as many times as you like. Each entry will be added to your total until sufficient funds have been obtained." + "\n" + "Recall the currency exchange:\n" + "\t\t29 Knuts = 1 Sickle\n" + "\t\t493 Knuts = 17 Sickles = 1 Galleon\n");

                        while (!change) {
                            System.out.print("Payment: ");
                            int ppfc = pp * 290, ee1fc = ee1 * 60, ee3fc = ee3 * 160, twrfc = twr * 1479, twafc = twa * 2465;
                            int totalBillFC = ppfc + ee1fc + ee3fc + twrfc + twafc;
                            int amount = sc.nextInt();
                            String currency = sc.next().toLowerCase().trim();
                            int amountDue = totalBillFC - total;
                            switch (currency) {
                                case "knuts":
                                    total += amount;
                                    amountDue = totalBillFC - total;
                                    System.out.println("\tYou have added " + amount + " Knuts to your total\n" + "\tYou owe " + amountDue + " Knuts");
                                    break;
                                case "sickles":
                                    total += (amount * 29);
                                    amountDue = totalBillFC - total;
                                    System.out.println("\tYou have added " + amount + " Knuts to your total\n" + "\tYou owe " + amountDue + " Knuts");
                                    break;
                                case "galleons":
                                    total += (amount * 29 * 17);
                                    amountDue = totalBillFC - total;
                                    System.out.println("\tYou have added " + amount + " Knuts to your total\n" + "\tYou owe " + amountDue + " Knuts");
                                    break;
                                default:
                                    System.out.println("Please enter a valid response.");
                                    break;

                            }

                            if (total < totalBillFC) {
                                System.out.println("Amount due: " + amountDue + " Knuts");
                                change = false;
                            } else if (total > totalBillFC) {
                                double changeDue = Math.abs(amountDue);
                                double galleonsDue = changeDue / (29 * 17);
                                double sicklesDue = (changeDue % (29 * 17)) / (29);
                                double knutsDue = (changeDue % (29 * 17)) % 29;

                                System.out.println("Change due: \n" + Math.round(galleonsDue) + "\tGalleons\n" + Math.round(sicklesDue) + "\tSickles\n" + Math.round(knutsDue) + "\tKnuts\n");
                                System.out.println("\n" + "Thank you for shopping at Weasleys' Wizard Wheezes in Hogsmeade!" + "\n");
                                change = true;
                                challenge = false;
                                help = false;
                            } else {
                                System.out.println("No change due!");
                                System.out.println("\n" + "Thank you for shopping at Weasleys' Wizard Wheezes in Hogsmeade!" + "\n");
                                change = true;
                                challenge = false;
                                help = false;
                            }
                        }
                    } else {
                        System.out.println("Please enter a valid response: ");
                    }
                }

                break;
            }
        }
    }
}