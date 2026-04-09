import java.io.*;
import java.util.Random;


public class Player extends Game implements Serializable {
    private static final long serialVersionUID = 1L;

    private Random random;
    private int score;
    private static final String SCORE_FILE = "player_score.ser";

    // Player data arrays
    private String[] clubs = {"Inter Miami", "Al Nassr", "Liverpool", "Barcelona", "Real Madrid", "PSG", "Man City", "Bayern"};
    private String[] leagues = {"MLS", "ROSHN", "Premier League", "La Liga", "La Liga", "Ligue 1", "Premier League", "Bundesliga"};
    private String[] nationalities = {"Argentina", "Portugal", "Egypt", "Poland", "England", "France", "Portugal", "Germany"};
    private String[] names = {"Messi", "Ronaldo", "Salah", "Lewandowski", "Bellingham", "Mbappe", "Dias", "Neuer"};

    public Player() {
        random = new Random();
        loadScore(); // Load the score when the game starts
    }

    @Override
    public void startGame() {
        int playerIndex = random.nextInt(clubs.length);
        int attempts = 8;

        System.out.println("Guess The Player Game");
        System.out.println("You have to guess the player by providing club, league, nationality, or name.");

        while (attempts > 0) {
            System.out.println("Attempts left: " + attempts);
            System.out.print("Enter your guess: ");
            String guess = scanner.nextLine();

            // Check if the guess matches any information about the player
            if (guess.equalsIgnoreCase(clubs[playerIndex]) ||
                guess.equalsIgnoreCase(leagues[playerIndex]) ||
                guess.equalsIgnoreCase(nationalities[playerIndex]) ||
                guess.equalsIgnoreCase(names[playerIndex])) {
                System.out.println("Correct guess!");
                score++; // Increment score if guessed correctly

                // Check if the guess is the player's name
                if (guess.equalsIgnoreCase(names[playerIndex])) {
                    System.out.println("Good job! The player was: " + names[playerIndex]);
                    promptToContinue();
                    return;
                }
            } else {
                System.out.println("Incorrect guess. Try again.");
                attempts--;
            }
        }

        // If all attempts used, game over
        gameOver();
    }

    private void promptToContinue() {
        System.out.println("1. Continue");
        System.out.println("2. Quit to Main Menu");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice == 1) {
            startGame();
        } else if (choice == 2) {
            // Save score and return to main menu
            saveScore();
        } else {
            System.out.println("Invalid choice. Exiting to Main Menu.");
            // Save score and return to main menu
            saveScore();
        }
    }

    private void saveScore() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SCORE_FILE))) {
            oos.writeInt(score);
            System.out.println("Score saved: " + score);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadScore() {
    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SCORE_FILE))) {
        score = ois.readInt();
        System.out.println("Score loaded: " + score);
    } catch (IOException e) {
        // Score file doesn't exist or couldn't be loaded, initialize score to 0
        score = 0;
    }
}


    @Override
    protected void gameOver() {
        System.out.println("Game over! You couldn't guess the correct answer.");
        promptToContinue();
    }
}
