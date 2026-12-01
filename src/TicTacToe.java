import java.util.Scanner;

public class TicTacToe {

    // Constants and class-level variables
    private static final int ROWS = 3;
    private static final int COLS = 3;

    private static String[][] board = new String[ROWS][COLS];

    private static Scanner console = new Scanner(System.in);

    public static void main(String[] args) {

        // PSEUDOCODE:
        // Ask players if they want to play.
        // Clear the board.
        // Set the first player to X.
        // Continue taking turns until someone wins or the game is tied.
        // Check for a win or tie after each move.
        // Switch players after each valid move.
        // Ask if players want to play again.

        boolean playAgain = true;

        while (playAgain) {

            clearBoard();

            String player = "X";

            int moveCount = 0;

            boolean gameOver = false;

            // Continue playing until there is a winner or tie
            while (!gameOver) {

                display();

                System.out.println("Player " + player + "'s turn.");

                // Get row and column from user
                int rowMove = SafeInput.getRangedInt(
                        console,
                        "Enter row (1-3): ",
                        1,
                        ROWS
                );

                int colMove = SafeInput.getRangedInt(
                        console,
                        "Enter column (1-3): ",
                        1,
                        COLS
                );

                // Convert coordinates to array indexes
                int row = rowMove - 1;
                int col = colMove - 1;

                // Check whether the move is valid
                while (!isValidMove(row, col)) {

                    System.out.println("That position is already taken. Try again.");

                    rowMove = SafeInput.getRangedInt(
                            console,
                            "Enter row (1-3): ",
                            1,
                            ROWS
                    );

                    colMove = SafeInput.getRangedInt(
                            console,
                            "Enter column (1-3): ",
                            1,
                            COLS
                    );

                    row = rowMove - 1;
                    col = colMove - 1;
                }

                // Record the player's move
                board[row][col] = player;

                moveCount++;

                // Check for a win
                if (isWin(player)) {

                    display();

                    System.out.println("Player " + player + " wins!");

                    gameOver = true;
                }

                // Check for a tie
                else if (isTie()) {

                    display();

                    System.out.println("The game is a tie!");

                    gameOver = true;
                }

                // Switch players
                else {

                    if (player.equals("X")) {
                        player = "O";
                    } else {
                        player = "X";
                    }
                }
            }

            // Ask whether players want another game
            playAgain = SafeInput.getYNConfirm(
                    console,
                    "Would you like to play again?"
            );
        }

        System.out.println("Thanks for playing Tic Tac Toe!");
    }

    // Clear the board
    private static void clearBoard() {

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                board[row][col] = " ";
            }
        }
    }

    // Display the Tic Tac Toe board
    private static void display() {

        System.out.println();

        for (int row = 0; row < ROWS; row++) {

            System.out.print(" ");

            for (int col = 0; col < COLS; col++) {

                System.out.print(board[row][col]);

                if (col < COLS - 1) {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if (row < ROWS - 1) {
                System.out.println("---+---+---");
            }
        }

        System.out.println();
    }

    // Check whether a move is valid
    private static boolean isValidMove(int row, int col) {

        return board[row][col].equals(" ");
    }

    // Check whether a player has won
    private static boolean isWin(String player) {

        return isColWin(player)
                || isRowWin(player)
                || isDiagnalWin(player);
    }

    // Check for a column win
    private static boolean isColWin(String player) {

        for (int col = 0; col < COLS; col++) {

            if (board[0][col].equals(player)
                    && board[1][col].equals(player)
                    && board[2][col].equals(player)) {

                return true;
            }
        }

        return false;
    }

    // Check for a row win
    private static boolean isRowWin(String player) {

        for (int row = 0; row < ROWS; row++) {

            if (board[row][0].equals(player)
                    && board[row][1].equals(player)
                    && board[row][2].equals(player)) {

                return true;
            }
        }

        return false;
    }

    // Check for a diagonal win
    private static boolean isDiagnalWin(String player) {

        // Check top-left to bottom-right
        if (board[0][0].equals(player)
                && board[1][1].equals(player)
                && board[2][2].equals(player)) {

            return true;
        }

        // Check top-right to bottom-left
        if (board[0][2].equals(player)
                && board[1][1].equals(player)
                && board[2][0].equals(player)) {

            return true;
        }

        return false;
    }

    // Check whether the game is tied
    private static boolean isTie() {

        // Check whether every position is filled
        boolean boardFull = true;

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                if (board[row][col].equals(" ")) {
                    boardFull = false;
                }
            }
        }

        if (boardFull) {
            return true;
        }

        // Check whether all possible winning combinations are blocked
        return !hasOpenWinningLine();
    }

    // Check whether any winning line is still possible
    private static boolean hasOpenWinningLine() {

        // Check rows
        for (int row = 0; row < ROWS; row++) {

            if (isOpenLine(
                    board[row][0],
                    board[row][1],
                    board[row][2])) {

                return true;
            }
        }

        // Check columns
        for (int col = 0; col < COLS; col++) {

            if (isOpenLine(
                    board[0][col],
                    board[1][col],
                    board[2][col])) {

                return true;
            }
        }

        // Check first diagonal
        if (isOpenLine(
                board[0][0],
                board[1][1],
                board[2][2])) {

            return true;
        }

        // Check second diagonal
        if (isOpenLine(
                board[0][2],
                board[1][1],
                board[2][0])) {

            return true;
        }

        return false;
    }

    // A winning line is open if it does not contain both X and O
    private static boolean isOpenLine(String a, String b, String c) {

        boolean hasX = a.equals("X") || b.equals("X") || c.equals("X");

        boolean hasO = a.equals("O") || b.equals("O") || c.equals("O");

        return !(hasX && hasO);
    }
}