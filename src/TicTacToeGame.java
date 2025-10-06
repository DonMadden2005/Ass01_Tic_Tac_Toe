public class TicTacToeGame {
    public static final char EMPTY = ' ';
    public static final char X = 'X';
    public static final char O = 'O';

    private char[][] board;
    private char currentPlayer;
    private int moveCount;

    public TicTacToeGame() {
        board = new char[3][3];
        reset();
    }

    public void reset() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                board[r][c] = EMPTY;
        currentPlayer = X;
        moveCount = 0;
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }

    // Attempt to make a move. Returns true if move was made, false if illegal.
    public boolean makeMove(int row, int col) {
        if (!isLegalMove(row, col)) {
            return false;
        }
        board[row][col] = currentPlayer;
        moveCount++;
        return true;
    }

    public boolean isLegalMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) return false;
        return board[row][col] == EMPTY;
    }

    public boolean checkWin() {
        // check rows
        for (int r = 0; r < 3; r++) {
            if (board[r][0] != EMPTY && board[r][0] == board[r][1] && board[r][1] == board[r][2]) return true;
        }
        // check cols
        for (int c = 0; c < 3; c++) {
            if (board[0][c] != EMPTY && board[0][c] == board[1][c] && board[1][c] == board[2][c]) return true;
        }
        // diagonals
        if (board[0][0] != EMPTY && board[0][0] == board[1][1] && board[1][1] == board[2][2]) return true;
        if (board[0][2] != EMPTY && board[0][2] == board[1][1] && board[1][1] == board[2][0]) return true;

        return false;
    }

    // tie if board full and no win
    public boolean isTie() {
        return moveCount >= 9 && !checkWin();
    }

    public void switchPlayer() {
        currentPlayer = (currentPlayer == X) ? O : X;
    }

    public char getMarkAt(int row, int col) {
        return board[row][col];
    }

    // Useful for 2D printing/debug (not used in GUI)
    public String boardToString() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                sb.append(board[r][c] == EMPTY ? '-' : board[r][c]);
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public int getMoveCount() {
        return moveCount;
    }
}
