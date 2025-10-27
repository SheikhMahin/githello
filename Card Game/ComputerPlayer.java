public class ComputerPlayer extends Player {
    public ComputerPlayer(String name) {
        super(name);
    }

    @Override
    public void dealHand(Deck deck) {
        super.dealHand(deck);
        System.out.println("Computer " + getName() + " is making decisions...");
        // Implement logic for computer decisions
    }
}
