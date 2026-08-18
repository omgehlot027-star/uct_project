import java.util.Scanner;

public class ChessBoard {
    private final String[][] board;

    public ChessBoard() {
        board = new String[8][8];
        initializeBoard();
    }

    private void initializeBoard() {
        // Initializing Pawns
        for (int i = 0; i < 8; i++) {
            board[1][i] = "P";  // Black pawns
            board[6][i] = "p";  // White pawns
        }

        // Initializing Rooks
        board[0][0] = "R"; board[0][7] = "R";
        board[7][0] = "r"; board[7][7] = "r";

        // Initializing Knights
        board[0][1] = "N"; board[0][6] = "N";
        board[7][1] = "n"; board[7][6] = "n";

        // Initializing Bishops
        board[0][2] = "B"; board[0][5] = "B";
        board[7][2] = "b"; board[7][5] = "b";

        // Initializing Queens
        board[0][3] = "Q"; board[7][3] = "q";

        // Initializing Kings
        board[0][4] = "K"; board[7][4] = "k";
    }

    public void printBoard() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                System.out.print((board[i][j] != null ? board[i][j] : ".") + " ");
            }
            System.out.println();
        }
    }

    // Method to move a piece from one position to another
    public boolean movePiece(String from, String to) {
        int fromRow = 8 - Character.getNumericValue(from.charAt(1));
        int fromCol = from.charAt(0) - 'a';
        int toRow = 8 - Character.getNumericValue(to.charAt(1));
        int toCol = to.charAt(0) - 'a';

        if (isValidMove(fromRow, fromCol, toRow, toCol)) {
            board[toRow][toCol] = board[fromRow][fromCol];
            board[fromRow][fromCol] = null;
            return true;
        } else {
            System.out.println("Invalid move");
            return false;
        }
    }

    // Basic move validation (you can expand this with actual rules for each piece)
    private boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol) {
        // Example condition: can't move to the same square
        return fromRow != toRow || fromCol != toCol;
    }

    public static void main(String[] args) {
        ChessBoard chessBoard = new ChessBoard();
        chessBoard.printBoard();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter move (e.g., e2 e4): ");
            String move = scanner.nextLine();
            String[] positions = move.split(" ");

            if (positions.length == 2) {
                boolean moved = chessBoard.movePiece(positions[0], positions[1]);
                if (moved) {
                    chessBoard.printBoard();
                }
            } else {
                System.out.println("Invalid input format");
            }
        }
    }
}

