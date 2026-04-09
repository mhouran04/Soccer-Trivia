import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Player playerGame = new Player();
        CL clGame = new CL();
        BD bdGame = new BD();
        WC wcGame = new WC();

        while (true) {
            System.out.println("Soccer Trivia Game");
            System.out.println("1. Guess The Player");
            System.out.println("2. Guess The Champions League Winner");
            System.out.println("3. Guess The Ballon d'or Winner");
            System.out.println("4. Guess The World Cup Winner");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    playerGame.startGame();
                    break;
                case 2:
                    clGame.startGame();
                    break;
                case 3:
                    bdGame.startGame();
                    break;
                case 4:
                    wcGame.startGame();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
