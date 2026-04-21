import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        System.out.println("Tic-Tac-Toe Board:\n");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        int toss = (int) (Math.random() * 2);

        char player1Symbol;
        char player2Symbol;
        String currentPlayer;

        if (toss == 0) {
            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayer = "Player 1";
        } else {
            player1Symbol = 'O';
            player2Symbol = 'X';
            currentPlayer = "Player 2";
        }

        System.out.println("\nToss Result:");
        System.out.println("Player 1: " + player1Symbol);
        System.out.println("Player 2: " + player2Symbol);
        System.out.println(currentPlayer + " will start first.");

        int slot = getUserInput();

        int[] position = convertSlotToIndex(slot);
        int row = position[0];
        int col = position[1];

        if (isValidMove(board, row, col)) {
            System.out.println("Valid move at Row: " + row + ", Column: " + col);
        } else {
            System.out.println("Invalid move. Try again.");
        }
    }

    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter a slot number (1-9): ");
        int input = sc.nextInt();
        return input;
    }

    public static int[] convertSlotToIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[] { row, col };
    }

    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        if (board[row][col] != '-') {
            return false;
        }
        return true;
    }
}
// Vedant Madhu