import java.util.Random;

public class UC2 {
    public static void main(String[] args) {

        // Step 1: Create and initialize the 3x3 board
        char[][] board = new char[3][3];

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }

        // Step 2: Print the board
        System.out.println("Tic-Tac-Toe Board:");
        System.out.println();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }

        System.out.println();

        // Step 3: Random toss to decide who starts
        Random random = new Random();
        int toss = random.nextInt(2); // generates 0 or 1

        // Step 4: Game state variables
        String currentPlayer;
        char player1Symbol;
        char player2Symbol;

        // Step 5: Assign symbols based on toss result
        if (toss == 0) {
            currentPlayer = "Player 1";
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = "Player 2";
            player1Symbol = 'O';
            player2Symbol = 'X';
        }

        // Step 6: Display the results
        System.out.println("--- Toss Result ---");
        System.out.println("Player 1 Symbol : " + player1Symbol);
        System.out.println("Player 2 Symbol : " + player2Symbol);
        System.out.println(currentPlayer + " will start the game!");
    }
}