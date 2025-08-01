
import java.util.Scanner;

public class TicTacToe {
    static char[][] board = {
            { ' ', ' ', ' ' },
            { ' ', ' ', ' ' },
            { ' ', ' ', ' ' }
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char currentPlayer = 'X';
        boolean gameEnded = false;

        System.out.println("Welcome to TicTacToe!");
        printBoard();

        while (!gameEnded) {
            System.out.println("Player " + currentPlayer + ",enter your move(row and column: 1-3):");
            int row = sc.nextInt();
            int col = sc.nextInt();

            // convert to 0 based index
            row--;
            col--;

            if (isValidMove(row, col)) {
                board[row][col] = currentPlayer;
                printBoard();
                if (checkWin(currentPlayer)) {
                    System.out.println("Player " + currentPlayer + "Wins!");
                } else if (isDraw()) {
                    System.out.println("It's a draw!");
                    gameEnded = true;
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';// Switch player
                }
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
        sc.close();

    }

    // print the current board
    static void printBoard() {
        System.out.println("------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("|");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + "|");
            }
            System.out.println();
            System.out.println("-----------");
        }

    }

    // check if move is valid
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
                col >= 0 && col < 3 &&
                board[row][col] == ' ';
    }

    // check if current player has won
    static boolean checkWin(char player) {
        // check rows and columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player &&
                    board[i][1] == player &&
                    board[i][2] == player) ||
                    (board[0][i] == player &&
                            board[1][i] == player &&
                            board[2][i] == player)) {
                return true;
            }
        }
        // check diagonals
        return (board[0][0] == player &&
                board[1][1] == player &&
                board[2][2] == player) ||
                (board[0][2] == player &&
                        board[1][1] == player &&
                        board[2][0] == player);
    }

    // check for a draw (board is full)
    static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ')
                    return false;
            }
        }
        return true;
    }
}
