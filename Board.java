// final class Board { ... } → prevents anyone from extending (extends Board) this class.
// It’s more of a design suggestion, not a requirement.
// If your game is small (like TicTacToe) and you don’t expect to extend Board later, you can safely make it final

public final class Board {
  private final char[][] board;
  private final int size;

  public Board(int size) {
      this.size = size;
      board = new char[size][size];
      initialize(); //without initialize(), your board will be filled with '\u0000'
  }

  public void initialize() {
      for (int i = 0; i < size; i++) {
          for (int j = 0; j < size; j++) {
              board[i][j] = ' ';
          }
      }
  }

  public boolean placeMark(int row, int col, char mark) {
      if (row >= 0 && row < size && col >= 0 && col < size && board[row][col] == ' ') {
          board[row][col] = mark;
          return true;
      }
      return false;
  }

  public boolean isFull() {
      for (int i = 0; i < size; i++) {
          for (int j = 0; j < size; j++) {
              if (board[i][j] == ' ') return false;
          }
      }
      return true;
  }

  public char[][] getBoard() {
      return board;
  }

  public void printBoard() {
    for (int i = 0; i < size; i++) {
        for (int j = 0; j < size; j++) {
            // If the cell is empty (space), print a placeholder
            char cell = (board[i][j] == ' ') ? '-' : board[i][j];
            System.out.print(" " + cell + " ");
            
            // Print vertical divider
            if (j < size - 1) System.out.print("|");
        }
        System.out.println();
        
        // Print horizontal divider (between rows)
        if (i < size - 1) {
            for (int k = 0; k < size; k++) {
                System.out.print("---");
                if (k < size - 1) System.out.print("+");
            }
            System.out.println();
        }
    }
}
}
