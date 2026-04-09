import java.io.*;
import java.util.Random;


public class BD extends Game implements Serializable {
    private static final long serialVersionUID = 1L;

    private Random random;
    private int score;
    private static final String SCORE_FILE = "bd_score.ser";

    // Winners data array
    private String[] winners = {
            "Shevchenko", "Ronaldinho", "Cannavaro", "Kaka", "Ronaldo", "Messi", "Messi",
            "Messi", "Messi", "Ronaldo", "Ronaldo", "Messi", "Ronaldo", "Ronaldo",
            "Modric", "Messi", "Lewandowski", "Messi", "Benzema", "Messi"
    };

    public BD() {
        random = new Random();
        loadScore(); // Load the score when the game starts
    }

    @Override
    public void startGame() {
        int attempts = 3;
        int year = 2004 + random.nextInt(20); // Random year between 2004 and 2023

        System.out.println("Guess The Ballon d'or Winner Game");
        System.out.println("You have to guess the Ballon d'or winner by providing the player's name.");

        while (attempts > 0) {
            System.out.println("Attempts left: " + attempts);
            System.out.print("Enter the winner of the Ballon d'or in " + year + ": ");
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
