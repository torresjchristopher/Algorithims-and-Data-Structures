//Christopher Torres            Assignment 2            Tuesday/Thursday 1:00 PM

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class assig2 {

    public static void main(String[] args) throws IOException {

        boolean playAgain = true;
        boolean game = true;

        while (playAgain) {

            Scanner ind = new Scanner(System.in);

            System.out.print("Enter Source Dictionary: ");
            String dict = ind.nextLine();

            Dictionary x = new Dictionary(dict);

            System.out.print("Welcome to the Word Changer Program\n\nHere is how to play:\n" + "\tFor each round you will see two randomly selected words.\n" + "\tYou will have 1 minute to convert the first word to the second\n" +
                    "\tusing only the following changes:\n" + "\t\tInsert a character at position k (with k starting at 0)\n" + "\t\tDelete a character at position k (with k starting at 0)\n" +
                    "\t\tChange a character at position k (with k starting at 0)\n" + "\tFor example, to change the word 'WEASEL' to 'SEASHELL' you could\n" + "\tdo the following:\n" +
                    "\t\t1) Change 'W' at position 0 to 'S': SEASEL\n" + "\t\t2) Insert 'H' at position 4: SEASHEL\n" + "\t\t3) Insert 'L' at position 7: SEASHELL\n" +
                    "\tYour goal is to make this conversion with the fewest changes.  Note\n" + "\tthat there may be more than one way to achieve this goal.\n");

            while (game) {

                System.out.print("Please enter your name (or <Enter> to quit): ");

                Scanner inn = new Scanner(System.in);
                String pName = inn.nextLine();

                if (pName.equals("")) {
                    break;
                }

                System.out.println("Welcome " + pName);

                String fName = pName + ".txt";

                File inFile = new File(fName);

                int rounds = 0, success = 0, opt = 0, tries = 0;

                if (inFile.exists()) {
                    System.out.println("Restoring player from file " + fName);

                    Scanner fileIn = new Scanner(inFile);
                    rounds = fileIn.nextInt();
                    fileIn.nextLine();
                    success = fileIn.nextInt();
                    fileIn.nextLine();
                    opt = fileIn.nextInt();
                    fileIn.nextLine();
                    tries = fileIn.nextInt();
                    fileIn.nextLine();
                }

                GamePlayer P = new GamePlayer(pName, rounds, success, opt, tries);

                boolean play = true;

                while (play) {

                    boolean yes = true;

                    System.out.println("Ready to play? (yes/no): ");
                    String ready = inn.nextLine().toUpperCase();

                    if (ready.equals("YES")) {

                        while (yes) {

                            Dictionary n = new Dictionary();        //dictionary to add used words to


                            String word = x.randWord(5, 9);
                            String word2 = x.randWord(5, 9);

                            while (true) {
                                if (word == null) { yes = false; break;}            //a check to see if word was found
                                if (!n.contains(word)) {n.addWord(word); break;}    //a check to find if word has been used in previous games
                                word = x.randWord(5, 9);
                            }

                            while (true) {
                                if (word2 == null) { yes = false; break;}
                                if (!n.contains(word2)) { n. addWord(word2); break;}
                                word2 = x.randWord(5, 9);
                            }


                            if (yes = false) {break;}                               //breaks from loop if either word cannot be found

                            int edits = 0;
                            boolean failure = false;

                            int d = Dictionary.distance(word, word2);

                            MyTimer T = new MyTimer(60000);
                            T.start();

                            StringBuilder first = new StringBuilder(word);

                            while (T.check()) {
                                Scanner choice = new Scanner(System.in);
                                failure = true;

                                System.out.print("Your goal is to convert '" + word + "' to '" + word2 + "' in 5 edits.\n" + "\nIndex:        0123456789 \n------        ---------- " +
                                        "\nCurrent Word:\t" + first + " \nWord 2:\t\t" + word2 + "\nHere are your options: \n\tC k v -- Change char at location k to value v" +
                                        "\n\tI k v -- Insert char at location k with value v \n\tD k   -- Delete char at location k \nOption choice > ");

                                String a = choice.next().toUpperCase();

                                if (T.check()){
                                    switch (a) {
                                        case "D":
                                            int k = choice.nextInt();
                                            first.deleteCharAt(k);
                                            break;
                                        case "I":
                                            k = choice.nextInt();
                                            char v = choice.next().charAt(0);
                                            first.insert(k, v);
                                            break;
                                        case "C":
                                            k = choice.nextInt();
                                            v = choice.next().charAt(0);
                                            first.setCharAt(k, v);
                                            break;
                                    }
                                    edits += 1;
                                }
                                else{
                                    System.out.println("Sorry, time is up... Your edit was not counted");
                                }

                                if (first.toString().equals(word2)) {
                                    failure = false;
                                    T.stop();
                                    break;
                                }
                            }
                            if (failure) {
                                P.failure();
                            } else {
                                P.success(edits, d);
                                if (edits == d) {
                                    System.out.println("Congratulations!\nYou have converted:\t\t" + word + "\ninto:\t\t\t" + word2 + "\nin " + edits + " edits\nYou used the minimal number of changes -- great job!\n" +
                                            "Here are your current stats:\n" + P.toString());
                                } else {
                                    System.out.println("Congratulations!\nYou have converted:\t\t" + word + "\ninto:\t\t\t" + word2 + "\nin " + edits + " edits\n" +
                                            "Here are your current stats:\n" + P.toString());
                                }
                            }

                            System.out.print("Would you like to play again? (Yes/no): ");
                            String again = inn.nextLine().toUpperCase();

                            if (again.equals("YES")) {
                                yes = true;
                            } else if (again.equals("NO")) {
                                System.out.println("Thanks for playing " + pName);
                                fName = pName + ".txt";
                                PrintWriter w = new PrintWriter(fName);
                                w.println(P.toStringFile());
                                w.close();
                                yes = false;
                            }
                        }
                    }
                    play = false;
                }
            }
            playAgain = false;
        }
    }
}
