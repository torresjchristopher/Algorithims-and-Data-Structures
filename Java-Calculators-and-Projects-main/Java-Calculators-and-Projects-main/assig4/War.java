//Ramirez CS401 Tuesday Thursday 1:00 PM
//Assignment 4 Christopher Torres

public class War {

    public static void main(String[] args) {

        int rounds = Integer.parseInt(args[0]);

        MultiDS deck = new MultiDS(52);


        for (int sv = 0; sv < Card.Suits.values().length; sv++) {
            for (int rv = 0; rv < Card.Ranks.values().length; rv++) {

                deck.addItem(new Card(Card.Suits.values()[sv], Card.Ranks.values()[rv]));

            }
        }

        deck.shuffle();

        MultiDS p1 = new MultiDS(26);
        MultiDS p2 = new MultiDS(26);

        MultiDS p1d = new MultiDS(52);
        MultiDS p2d = new MultiDS(52);

        System.out.println("Welcome to the Game of War!");

        System.out.println("Now dealing the cards to the players...\n");
        for (int i = 0; i < 26; i++) {
            p1.addItem(deck.removeItem());
            p2.addItem(deck.removeItem());
        }


        System.out.println("Here is Player 0's Hand:" + "\n" + p1.toString() + "\n");

        System.out.println("Here is Player 1's Hand:" + "\n" + p2.toString() + "\n");

        System.out.println("Starting the WAR!");

        int currentRound = 0;

        while (currentRound < rounds && !(p1d.empty() && p2.empty())) {

            attack(p1, p2, currentRound, p1d, p2d);
            currentRound++;

        }

        winner(p1, p1d, p2, p2d, currentRound);

    }

    public static void winner(MultiDS p1, MultiDS p1d, MultiDS p2, MultiDS p2d, int rounds) {
        int player1score = p1.size() + p1d.size();
        int player2score = p2.size() + p2d.size();

        System.out.println("After " + rounds + " rounds here is the status:");
        System.out.println("\tPlayer 0 has " + player1score + " cards");
        System.out.println("\tPlayer 1 has " + player2score + " cards");

        if (player1score > player2score) {

            System.out.println("Player 0 wins!");

        } else if (player2score > player1score) {

            System.out.println("Player 1 wins!");

        } else if (player1score == player2score) {

            System.out.println("It's a Tie!");

        }
    }

    public static void attack(MultiDS p1, MultiDS p2, int round, MultiDS p1d, MultiDS p2d) {
        if (p1.empty()) {
            System.out.println("\tGetting and shuffling the pile for player 0");

            while (!p1d.empty()) {
                p1.addItem(p1d.removeItem());
            }
            p1.shuffle();
        }
        if (p2.empty()) {
            System.out.println("\tGetting and shuffling the pile for player 1");

            while (!p2d.empty()) {
                p2.addItem(p2d.removeItem());
            }
            p2.shuffle();
        }

        MultiDS attackers = new MultiDS(2);

        Card CardP1 = (Card) p1.removeItem();
        attackers.addItem(CardP1);

        Card CardP2 = (Card) p2.removeItem();
        attackers.addItem(CardP2);

        if (CardP1.compareTo(CardP2) == 0) {

            System.out.println("\tWAR: " + CardP1 + " ties " + CardP2);

            tie(p1, p2, attackers, round, p1d, p2d);

        } else if (CardP1.compareTo(CardP2) > 0) {

            System.out.println("Player 0 wins Rnd " + round + ": " + CardP1 + " beats " + CardP2 + " : " + attackers.size() + " cards");

            while (!attackers.empty()) {

                p1d.addItem(attackers.removeItem());

            }

            attackers.clear();
        } else if (CardP1.compareTo(CardP2) < 0) {

            System.out.println("Player 1 wins Rnd " + round + ": " + CardP2 + " beats " + CardP1 + " : " + attackers.size() + " cards");

            while (!attackers.empty()) {

                p2d.addItem(attackers.removeItem());

            }
            attackers.clear();
        }

    }

    public static void tie(MultiDS p1, MultiDS p2, MultiDS attackers, int round, MultiDS p1d, MultiDS p2d) {

        if (p1.size() <= 1) {
            System.out.println("\tGetting and shuffling the pile for player 0");

            while (!p1d.empty()) {
                p1.addItem(p1d.removeItem());
            }

            p1.shuffle();
        }
        if (p2.size() <= 1) {

            System.out.println("\tGetting and shuffling the pile for player 1");

            while (!p2d.empty()) {
                p2.addItem(p2d.removeItem());
            }
            p2.shuffle();
        }

        Card P1Gamble = (Card) p1.removeItem();
        attackers.addItem(P1Gamble);

        Card P2Gamble = (Card) p2.removeItem();
        attackers.addItem(P2Gamble);

        Card CardP1 = (Card) p1.removeItem();
        attackers.addItem(CardP1);

        Card CardP2 = (Card) p2.removeItem();
        attackers.addItem(CardP2);

        System.out.println("\tPlayer 0: " + P1Gamble + " and " + "Player 1: " + P2Gamble + " are at risk");


        if (CardP1.compareTo(CardP2) == 0) {
            System.out.println("\tWAR: " + CardP1 + " ties " + CardP2);
            tie(p1, p2, attackers, round, p1d, p2d);
        } else if (CardP1.compareTo(CardP2) > 0) {
            System.out.println("Player 0 wins Rnd " + round + ": " + CardP1 + " beats " + CardP2 + " : " + attackers.size() + " cards");
            while (!attackers.empty()) {
                p1d.addItem(attackers.removeItem());
            }
            attackers.clear();
        } else if (CardP1.compareTo(CardP2) < 0) {
            System.out.println("Player 1 wins Rnd " + round + ": " + CardP2 + " beats " + CardP1 + " : " + attackers.size() + " cards");
            while (!attackers.empty()) {
                p2d.addItem(attackers.removeItem());
            }
            attackers.clear();
        }
    }
}