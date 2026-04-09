import java.util.Scanner;


public abstract class Game {
    protected Scanner scanner;

    public Game() {
        scanner = new Scanner(System.in);
    }

    public abstract void startGame();

    protected void gameOver() {
        System.out.println("Game over!");
        System.out.println("1. Try Again");
        System.out.println("2. Quit to Main Menu");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice == 1) {
            startGame();
        } else if (choice == 2) {
            // Return to main menu
        } else {
            System.out.println("Invalid choice. Exiting to Main Menu.");
            // Return to main menu
        }
    }
}
