import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeFrame extends JFrame {
    private TicTacToeGame game;
    private TicTacToeButton[][] buttons;
    private JButton quitButton;

    public TicTacToeFrame() {
        super("Tic Tac Toe - GUI");
        game = new TicTacToeGame();
        buttons = new TicTacToeButton[3][3];

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // === BOARD PANEL ===
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 8, 8));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        BoardButtonListener listener = new BoardButtonListener();

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                TicTacToeButton b = new TicTacToeButton(r, c);
                b.setPreferredSize(new Dimension(100, 100)); // ✅ make buttons big enough
                b.addActionListener(listener);
                buttons[r][c] = b;
                boardPanel.add(b);
            }
        }

        // === CONTROL PANEL ===
        JPanel control = new JPanel(new FlowLayout(FlowLayout.CENTER));
        quitButton = new JButton("Quit");
        quitButton.setFont(new Font("Arial", Font.BOLD, 16));
        quitButton.addActionListener(e -> onQuit());
        control.add(quitButton);

        // === ADD COMPONENTS TO FRAME ===
        add(boardPanel, BorderLayout.CENTER);
        add(control, BorderLayout.SOUTH);

        // === WINDOW SETTINGS ===
        setPreferredSize(new Dimension(400, 450)); // ✅ ensures enough space
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
        updateBoardUI();
    }

    private void onQuit() {
        int option = JOptionPane.showConfirmDialog(this, "Do you really want to quit?", "Quit", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Goodbye!");
            System.exit(0);
        }
    }

    private void updateBoardUI() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c].setMark(game.getMarkAt(r, c));
            }
        }
    }

    private void resetForNewGame() {
        game.reset();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c].setMark(TicTacToeGame.EMPTY);
                buttons[r][c].setEnabled(true);
            }
        }
        updateBoardUI();
        setTitle("Tic Tac Toe - Player " + game.getCurrentPlayer() + "'s turn");
    }

    // === INNER CLASS: BOARD LISTENER ===
    private class BoardButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            TicTacToeButton btn = (TicTacToeButton) e.getSource();
            int row = btn.getRow();
            int col = btn.getCol();

            boolean moved = game.makeMove(row, col);
            if (!moved) {
                JOptionPane.showMessageDialog(TicTacToeFrame.this,
                        "Illegal move: square already taken. Try another square.",
                        "Illegal Move", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // ✅ reflect the move to UI
            btn.setMark(game.getCurrentPlayer());

            boolean isWin = false;
            boolean isTie = false;

            if (game.getMoveCount() >= 5) {
                isWin = game.checkWin();
            }
            if (game.getMoveCount() >= 7) {
                isTie = game.isTie();
            }

            if (isWin) {
                String winner = String.valueOf(game.getCurrentPlayer());
                JOptionPane.showMessageDialog(TicTacToeFrame.this,
                        "Player " + winner + " wins!", "We have a winner!", JOptionPane.INFORMATION_MESSAGE);
                int choice = JOptionPane.showConfirmDialog(TicTacToeFrame.this,
                        "Play another game?", "Play Again?", JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    resetForNewGame();
                } else {
                    JOptionPane.showMessageDialog(TicTacToeFrame.this, "Thanks for playing!");
                    System.exit(0);
                }
            } else if (isTie) {
                JOptionPane.showMessageDialog(TicTacToeFrame.this,
                        "The game is a tie!", "Tie Game", JOptionPane.INFORMATION_MESSAGE);
                int choice = JOptionPane.showConfirmDialog(TicTacToeFrame.this,
                        "Play another game?", "Play Again?", JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    resetForNewGame();
                } else {
                    JOptionPane.showMessageDialog(TicTacToeFrame.this, "Thanks for playing!");
                    System.exit(0);
                }
            } else {
                game.switchPlayer();
                setTitle("Tic Tac Toe - Player " + game.getCurrentPlayer() + "'s turn");
            }
        }
    }
}