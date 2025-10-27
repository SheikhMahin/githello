import java.io.*;
import java.util.*;

public class HighScore {
    private static final String FILE_PATH = "high_scores.txt";

    public static void addHighScore(String playerName, int score, int rounds) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(score / rounds + " " + playerName + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void displayHighScores() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            List<String> scores = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                scores.add(line);
            }
            Collections.sort(scores);
            System.out.println("\nHigh Scores:");
            for (int i = 0; i < Math.min(5, scores.size()); i++) {
                System.out.println(scores.get(i));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
