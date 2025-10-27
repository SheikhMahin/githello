import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    private ArrayList<Player> players;
    private int numRounds;
    private Deck deck;
    private Scanner scanner;

    public Game(ArrayList<Player> players, int numRounds) {
        this.players = players;
        this.numRounds = numRounds;
        this.deck = new Deck();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        for (int round = 1; round <= numRounds; round++) {
            System.out.println("Starting Round " + round);
            for (Player player : players) {
                playRound(player);
            }
        }
        displayFinalScores();
    }

    private void playRound(Player player) {
        player.dealHand(deck);
        player.displayHand();

        System.out.println(player.getName() + ", select 2 or more cards to remove (enter indices 0-4):");
        ArrayList<Card> cardsToRemove = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            int cardIndex = scanner.nextInt();
            cardsToRemove.add(player.getHand().get(cardIndex));
        }
        player.removeCards(cardsToRemove);

        while (player.getHand().size() < 3) {
            player.addCard(deck.deal());
        }

        int roundScore = Score.calculate(player.getHand());
        player.addScore(roundScore);
        System.out.println(player.getName() + "'s score for the round: " + roundScore);
    }

    private void displayFinalScores() {
        System.out.println("\nFinal Scores:");
        for (Player player : players) {
            System.out.println(player.getName() + ": " + player.getScore());
        }
    }
}
