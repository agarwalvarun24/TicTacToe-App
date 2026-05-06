public class UC1 {
    public static void main(String[] args) {
        
        // Step 1: Create and initialize the 3x3 board
        char[][] board = new char[3][3];
        
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
        
        // Step 2: Print the board in a readable format
        System.out.println("Tic-Tac-Toe Board:");
        System.out.println();
        
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }
}