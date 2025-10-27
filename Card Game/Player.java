import java.util.ArrayList;

public class Player {
    private String name;
    private ArrayList<Card> hand;
    private int score;

    public Player(String name) {
        this.name = name;
        hand = new ArrayList<>();
        score = 0;
    }

    public String getName() {
        return name;
    }

    public void dealHand(Deck deck) {
        hand.clear();
        for (int i = 0; i < 5; i++) {
            hand.add(deck.deal());
        }
    }

    public void displayHand() {
        System.out.println(name + "'s hand: " + hand);
    }

    public ArrayList<Card> getHand() {
        return hand;
    }

    public void addScore(int roundScore) {
        score += roundScore;
    }

    public int getScore() {
        return score;
    }

    public void removeCards(ArrayList<Card> cardsToRemove) {
        hand.removeAll(cardsToRemove);
    }

    public void addCard(Card card) {
        hand.add(card);
    }
}
