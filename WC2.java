import java.io.*;
import java.util.Random;


public class WC extends Game implements Serializable {
    private static final long serialVersionUID = 1L;

    private Random random;
    private int score;
    private static final String SCORE_FILE = "wc_score.ser";

    // Winners data array for the last 10 FIFA World Cups
    private String[] winners = {
        "Argentina", "France", "Germany", "Spain", "Italy", "Brazil", "France",
        "Brazil", "Germany", "Argentina"
    };

    // Corresponding years of the last 10 FIFA World Cups
    private int[] years = {
        2022, 2018, 2014, 2010, 2006, 2002, 1998, 1994, 1990, 1986
    };

    public WC() {
        random = new Random();
        loadScore(); // Load the score when the game starts
    }

    @Override
    public void startGame() {
        int attempts = 3;

        // Randomly select a World Cup year
        int index = random.nextInt(years.length);
        int year = years[index];
        String winner = winners[index];

        System.out.println("Guess The FIFA World Cup Winner Game");
        System.out.println("You have to guess the FIFA World Cup winner by providing the player's name.");

        while (attempts > 0) {
            System.out.println("Attempts left: " + attempts);
            System.out.print("Enter the winner of the FIFA World Cup in " + year + ": ");
            String userGuess = scanner.nextLine();

            if (userGuess.equalsIgnoreCase(winner)) {
                System.out.println("Congratulations! You guessed it right! The winner in " + year + " was " + winner);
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
