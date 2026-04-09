import java.io.*;
import java.util.Random;

public class CL extends Game implements Serializable {
    private static final long serialVersionUID = 1L;

    private Random random;
    private int score;

    // Winners data array
    private String[] winners = {
            "Porto", "Liverpool", "AC Milan", "Barcelona", "Manchester United", "Barcelona",
            "Inter Milan", "Barcelona", "Chelsea", "Bayern Munich", "Real Madrid", "Barcelona",
            "Real Madrid", "Real Madrid", "Real Madrid", "Liverpool", "Bayern Munich",
            "Chelsea", "Real Madrid", "Manchester City"
    };

    private static final String SCORE_FILE = "cl_score.ser";

    public CL() {
        random = new Random();
        loadScore(); // Load the score when the game starts
    }

    @Override
    public void startGame() {
        int attempts = 3;
        int year = 2004 + random.nextInt(20); // Random year between 2004 and 2023

        System.out.println("Guess The Champions League Winner Game");
        System.out.println("You have to guess the Champions League winner by providing the club name.");

        while (attempts > 0) {
            System.out.println("Attempts left: " + attempts);
            System.out.print("Enter the winner of the UEFA Champions League in " + year + ": ");
            String userGuess = scanner.nextLine();

            if (userGuess.equalsIgnoreCase(winners[year - 2004])) {
                System.out.println("Congratulations! You guessed it right! The winner in " + year + " was " + winners[year - 2004]);
                score++; // Increment score if guessed correctly
                promptToContinue();
                return;
            } else {
                System.out.println("Wrong guess! Try again.");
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
