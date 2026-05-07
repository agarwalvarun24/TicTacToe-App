import java.util.Random;
import java.util.Scanner;

public class UC10 {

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
    }

    // UC7: Method for computer to make a random valid move
    static int computerMove(char[][] board) {
        Random random = new Random();
        int slot;
        int[] rowCol;

        System.out.println("Computer is thinking...");

        while (true) {
            slot = random.nextInt(9) + 1;
            rowCol = getRowColumn(slot);
            if (isValidMove(board, rowCol[0], rowCol[1])) {
                System.out.println("Computer selected slot: " + slot);
                return slot;
            }
        }
    }

    // UC1: Method to print the board
    static void printBoard(char[][] board) {
        System.out.println();
        System.out.println("  1 2 3");
        for (int row = 0; row < 3; row++) {
            System.out.print((row * 3 + 1) + " ");
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // UC9: Method to check for a win
    static boolean checkWin(char[][] board, char symbol) {

        // Check all 3 rows
        for (int row = 0; row < 3; row++) {
            if (board[row][0] == symbol &&
                board[row][1] == symbol &&
                board[row][2] == symbol) {
                System.out.println("Winning combination: Row " + row);
                return true;
            }
        }

        // Check all 3 columns
        for (int col = 0; col < 3; col++) {
            if (board[0][col] == symbol &&
                board[1][col] == symbol &&
                board[2][col] == symbol) {
                System.out.println("Winning combination: Column " + col);
                return true;
            }
        }

        // Check diagonal (top-left to bottom-right)
        if (board[0][0] == symbol &&
            board[1][1] == symbol &&
            board[2][2] == symbol) {
            System.out.println("Winning combination: Diagonal (top-left to bottom-right)");
            return true;
        }

        // Check diagonal (top-right to bottom-left)
        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][0] == symbol) {
            System.out.println("Winning combination: Diagonal (top-right to bottom-left)");
            return true;
        }

        return false;
    }

    // UC10: Method to check for a draw
    static boolean checkDraw(char[][] board) {

        // Counting Logic & Boolean Flag
        int emptyCells = 0;
        boolean drawFound = false;

        // Loop Traversal - scan every cell
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == '-') {
                    emptyCells++; // Count empty cells
                }
            }
        }

        // Display remaining cells info
        System.out.println("Empty cells remaining: " + emptyCells);

        // If no empty cells remain, it's a draw
        if (emptyCells == 0) {
            drawFound = true;
        }

        return drawFound;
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
        System.out.println("============================");
        System.out.println("     TIC-TAC-TOE GAME      ");
        System.out.println("============================");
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

        // UC8: Game state flags
        boolean gameOver = false;
        int totalMoves = 0;

        // UC8: Main game loop
        while (!gameOver) {

            System.out.println("--- " + currentPlayer + "'s Turn ---");

            int slot;
            int[] rowCol;
            char currentSymbol;

            if (currentPlayer.equals("Player 1")) {
                currentSymbol = player1Symbol;

                // UC3: Get player input with validation loop
                while (true) {
                    slot = getPlayerInput();

                    // UC4: Convert slot to row and column
                    rowCol = getRowColumn(slot);

                    // UC5: Validate the move
                    if (isValidMove(board, rowCol[0], rowCol[1])) {
                        break;
                    } else {
                        System.out.println("Slot already taken or invalid! Try again.");
                    }
                }

            } else {
                currentSymbol = computerSymbol;

                // UC7: Computer makes a move
                slot = computerMove(board);
                rowCol = getRowColumn(slot);
            }

            // UC6: Update the board
            updateBoard(board, rowCol[0], rowCol[1], currentSymbol);
            totalMoves++;

            // Print updated board
            printBoard(board);

            // UC9: Check for win
            if (checkWin(board, currentSymbol)) {
                System.out.println("============================");
                System.out.println(currentPlayer + " WINS! Congratulations!");
                System.out.println("============================");
                gameOver = true;
            }

            // UC10: Check for draw
            else if (checkDraw(board)) {
                System.out.println("============================");
                System.out.println("It's a DRAW! Well played!");
                System.out.println("============================");
                gameOver = true;
            }

            // UC8: Switch turns
            else {
                if (currentPlayer.equals("Player 1")) {
                    currentPlayer = "Computer";
                } else {
                    currentPlayer = "Player 1";
                }
            }
        }

        System.out.println("Total moves played: " + totalMoves);
        System.out.println("Thanks for playing!");
    }
}