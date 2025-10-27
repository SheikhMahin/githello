import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to 15from3!");

        // Select number of players
        System.out.print("Enter the number of players (1-6): ");
        int numPlayers = scanner.nextInt();
        scanner.nextLine(); // Consume the newline

        ArrayList<Player> players = new ArrayList<>();
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter Player " + (i + 1) + "'s name: ");
            String playerName = scanner.nextLine();
            if (playerName.equalsIgnoreCase("Computer")) {
                players.add(new ComputerPlayer(playerName));
            } else {
                players.add(new Player(playerName));
            }
        }

        // Select number of rounds
        System.out.print("Enter number of rounds (1-5): ");
        int numRounds = scanner.nextInt();
        scanner.nextLine(); // Consume the newline

        // Initialize and start the game
        Game game = new Game(players, numRounds);
        game.start();

        // Show high scores at the end
        HighScore.displayHighScores();
    }
}
