import java.util.Scanner;

public class Game {
    private final Board board;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    private final Scanner scanner;

    public Game(int size) {
        board = new Board(size);
        scanner = new Scanner(System.in);

        System.out.print("Enter name for Player 1 (X): ");
        player1 = new Player(scanner.nextLine(), 'X');

        System.out.print("Enter name for Player 2 (O): ");
        player2 = new Player(scanner.nextLine(), 'O');

        currentPlayer = player1;
    }

    public void start() {
        while (true) {
            board.printBoard();
            System.out.println(currentPlayer.getName() + "'s turn (" + currentPlayer.getMark() + ")");
            System.out.print("Enter row and column: ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            if (!board.placeMark(row, col, currentPlayer.getMark())) {
                System.out.println("Invalid move, try again!");
                continue;
            }

            if (checkWin()) {
                board.printBoard();
                System.out.println(currentPlayer.getName() + " wins!");
                break;
            }

            if (board.isFull()) {
                board.printBoard();
                System.out.println("It's a draw!");
                break;
            }

            switchPlayer();
        }
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    private boolean checkWin() {
        char[][] b = board.getBoard();
        int size = b.length;
        char mark = currentPlayer.getMark();

        // Check rows
        for (int i = 0; i < size; i++) {
            boolean win = true;
            for (int j = 0; j < size; j++) {
                if (b[i][j] != mark) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Check columns
        for (int j = 0; j < size; j++) {
            boolean win = true;
            for (int i = 0; i < size; i++) {
                if (b[i][j] != mark) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Check main diagonal
        boolean win = true;
        for (int i = 0; i < size; i++) {
            if (b[i][i] != mark) {
                win = false;
                break;
            }
        }
        if (win) return true;

        // Check anti-diagonal
        win = true;
        for (int i = 0; i < size; i++) {
            if (b[i][size - 1 - i] != mark) {
                win = false;
                break;
            }
        }
        return win;
    }
}
