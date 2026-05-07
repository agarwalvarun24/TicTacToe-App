import java.util.Random;
import java.util.Scanner;

public class UC7 {

    // UC3: Method to get player input
    static int getPlayerInput() {
        Scanner scanner = new Scanner(System.in);
        int slot;
        System.out.print("Enter a slot number (1-9): ");
        slot = scanner.nextInt();
        return slot;
    }

    // UC4: Method to convert slot number to row and column
    static int[] getRowColumn(int slot) {
        int[] rowCol = new int[2];

        slot = slot - 1;

        rowCol[0] = slot / 3;
        rowCol[1] = slot % 3;

        return rowCol;
    }

    // UC5: Method to validate the move
    static boolean isValidMove(char[][] board, int row, int col) {

        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }

    // UC6: Method to update the board
    static void updateBoard(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
        System.out.println("Board updated with '" + symbol + "' at Row: " + row + ", Column: " + col);
    }

    // UC7: Method for computer to make a random valid move
    static int computerMove(char[][] board) {
        Random random = new Random();
        int slot;
        int[] rowCol;

        System.out.println("Computer is thinking...");

        // Keep generating random slots until a valid one is found
        while (true) {
            slot = random.nextInt(9) + 1; // Generate slot between 1 and 9
            rowCol = getRowColumn(slot);  // Convert to row and column

            // Check if the move is valid
            if (isValidMove(board, rowCol[0], rowCol[1])) {
                System.out.println("Computer selected slot: " + slot);
                return slot; // Return the valid slot
            }
        }
    }

    // UC1: Method to print the board
    static void printBoard(char[][] board) {
        System.out.println();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // UC1: Create and initialize the 3x3 board
        char[][] board = new char[3][3];

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }

        // UC1: Print the initial board
        System.out.println("Tic-Tac-Toe Board:");
        printBoard(board);

        // UC2: Random toss to decide who starts
        Random random = new Random();
        int toss = random.nextInt(2);

        String currentPlayer;
        char player1Symbol;
        char computerSymbol;

        if (toss == 0) {
            currentPlayer = "Player 1";
            player1Symbol = 'X';
            computerSymbol = 'O';
        } else {
            currentPlayer = "Computer";
            player1Symbol = 'O';
            computerSymbol = 'X';
        }

        System.out.println("--- Toss Result ---");
        System.out.println("Player 1 Symbol : " + player1Symbol);
        System.out.println("Computer Symbol : " + computerSymbol);
        System.out.println(currentPlayer + " will start the game!");
        System.out.println();

        // UC3 / UC7: Get move based on who is playing
        int slot;
        int[] rowCol;

        if (currentPlayer.equals("Player 1")) {

            // Human player move
            System.out.println("--- Player Input ---");
            System.out.println("Player 1, it's your turn!");
            slot = getPlayerInput();
            System.out.println("Player 1 selected slot: " + slot);
            System.out.println();

            // UC4: Convert slot to row and column
            System.out.println("--- Slot Conversion ---");
            rowCol = getRowColumn(slot);
            System.out.println("Slot " + slot + " maps to -> Row: " + rowCol[0] + ", Column: " + rowCol[1]);
            System.out.println();

            // UC5: Validate the move
            System.out.println("--- Move Validation ---");
            boolean valid = isValidMove(board, rowCol[0], rowCol[1]);

            if (valid) {
                System.out.println("Move is valid! Proceeding...");
                System.out.println();

                // UC6: Update the board
                System.out.println("--- Board Update ---");
                updateBoard(board, rowCol[0], rowCol[1], player1Symbol);
                System.out.println("Updated Board:");
                printBoard(board);

            } else {
                System.out.println("Move rejected! Please try again.");
            }

        } else {

            // Computer player move
            System.out.println("--- Computer Move ---");
            slot = computerMove(board);

            // UC4: Convert slot to row and column
            rowCol = getRowColumn(slot);
            System.out.println("Slot " + slot + " maps to -> Row: " + rowCol[0] + ", Column: " + rowCol[1]);
            System.out.println();

            // UC6: Update the board
            System.out.println("--- Board Update ---");
            updateBoard(board, rowCol[0], rowCol[1], computerSymbol);
            System.out.println("Updated Board:");
            printBoard(board);
        }
    }
}