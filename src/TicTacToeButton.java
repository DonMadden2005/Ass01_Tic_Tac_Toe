import javax.swing.*;
import java.awt.*;

public class TicTacToeButton extends JButton {
    private final int row;
    private final int col;

    public TicTacToeButton(int row, int col) {
        super("");
        this.row = row;
        this.col = col;

        // Make text large, bold, and centered
        setFont(new Font("Arial", Font.BOLD, 48));
        setFocusPainted(false);
        setBackground(Color.WHITE);    // ensures contrast
        setForeground(Color.BLACK);    // ensures visible text
        setOpaque(true);
        setBorderPainted(true);
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void setMark(char mark) {
        if (mark == TicTacToeGame.EMPTY) {
            setText("");
            setEnabled(true);
        } else {
            setText(String.valueOf(mark));
            setEnabled(false);
        }

        // Force redraw in case text doesn't appear immediately
        repaint();
    }
}
