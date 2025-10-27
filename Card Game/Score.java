import java.util.ArrayList;

public class Score {
    public static int calculate(ArrayList<Card> hand) {
        int totalValue = hand.stream().mapToInt(Card::getValue).sum();
        int score = Math.abs(15 - totalValue);

        // Check bonuses
        boolean sameSuit = hand.stream().allMatch(c -> c.getSuit().equals(hand.get(0).getSuit()));
        boolean sameColor = hand.stream().allMatch(c -> c.getSuit().equals("Hearts") || c.getSuit().equals("Diamonds")) ||
                hand.stream().allMatch(c -> c.getSuit().equals("Clubs") || c.getSuit().equals("Spades"));
        if (sameColor) score -= 1;
        if (sameSuit) score -= 2;

        return score;
    }
}

