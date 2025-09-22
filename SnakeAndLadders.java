// SnakeAndLadders.java
import java.util.*;

public class SnakeAndLadders {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("🎲 Welcome to Snake and Ladders! 🎲");
        System.out.println("========================================");
        
        try {
            playInteractiveGame();
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
    
    /**
     * Play standard interactive game
     */
    private static void playInteractiveGame() {
        List<Player> players = createPlayers();
        Board board = new Board(); // Standard 100-cell board
        Dice dice = new Dice(); // Standard 6-sided dice
        
        Game game = new Game(players, board, dice);
        game.startGame();
    }
    
    /**
     * Create players based on user input
     */
    private static List<Player> createPlayers() {
        List<Player> players = new ArrayList<>();
        
        System.out.print("Enter number of players (2-8): ");
        int numPlayers = 2;
        try {
            numPlayers = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            if (numPlayers < 2) {
                System.out.println("Minimum 2 players required, using 2 players.");
                numPlayers = 2;
            } else if (numPlayers > 8) {
                System.out.println("Maximum 8 players allowed, using 8 players.");
                numPlayers = 8;
            }
        } catch (Exception e) {
            System.out.println("Invalid input, using 2 players.");
            scanner.nextLine(); // Clear invalid input
        }
        
        // Create players
        for (int i = 1; i <= numPlayers; i++) {
            System.out.print("Enter name for Player " + i + ": ");
            String name = scanner.nextLine().trim();
            
            if (name.isEmpty()) {
                name = "Player" + i;
            }
            
            players.add(new Player(name, '0')); // Symbol will be reassigned by Game class
        }
        
        return players;
    }
}