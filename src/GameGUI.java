import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameGUI extends JFrame {
    private JButton[][] boardButtons = new JButton[10][10];
    private JLabel missLabel, strikeLabel, totalMissLabel, totalHitLabel;
    private GameBoard gameBoard;

    private int missCount = 0;
    private int strikeCount = 0;
    private int totalMisses = 0;
    private int totalHits = 0;

    public GameGUI() {
        gameBoard = new GameBoard();
        setTitle("Lab 07C: BattleShip");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(10, 10));
        initializeBoard(boardPanel);
        add(boardPanel, BorderLayout.CENTER);

        JPanel statusPanel = new JPanel(new GridLayout(2, 2));
        missLabel = new JLabel("Current Misses: 0/5");
        strikeLabel = new JLabel("Strikes: 0/3");
        totalMissLabel = new JLabel("Total Misses: 0");
        totalHitLabel = new JLabel("Total Hits: 0");

        statusPanel.add(missLabel);
        statusPanel.add(strikeLabel);
        statusPanel.add(totalMissLabel);
        statusPanel.add(totalHitLabel);
        add(statusPanel, BorderLayout.SOUTH);

        JPanel controlPanel = new JPanel();
        JButton quitBtn = new JButton("Quit");
        JButton playAgainBtn = new JButton("Play Again");

            quitBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?", "Quit", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

            playAgainBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Start a new game? Current progress will be lost.", "New Game", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new GameGUI();
            }
        });

        controlPanel.add(playAgainBtn);
        controlPanel.add(quitBtn);
        add(controlPanel, BorderLayout.NORTH);

        setSize(800, 800);
        setVisible(true);
    }

    private void initializeBoard(JPanel panel) {
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                boardButtons[r][c] = new JButton("~");
                int row = r;
                int col = c;

                boardButtons[r][c].addActionListener(e -> handleMove(row, col));
                panel.add(boardButtons[r][c]);
            }
        }
    }

    private void handleMove(int r, int c) {
        Ship hitShip = gameBoard.getShipAt(r, c);

        if (hitShip != null) {
            boardButtons[r][c].setText("X");
            boardButtons[r][c].setBackground(Color.RED);
            totalHits++;
            missCount = 0;

            hitShip.recordHit();
            if (hitShip.isSunk()) {
                JOptionPane.showMessageDialog(this, hitShip.getName() + " Sunk!");
            }
        } else {
            boardButtons[r][c].setText("M");
            boardButtons[r][c].setBackground(Color.YELLOW);
            missCount++;
            totalMisses++;

            if (missCount >= 5) {
                strikeCount++;
                missCount = 0;
                JOptionPane.showMessageDialog(this, "5 Misses! You earned a STRIKE!");
            }
        }

        updateLabels();
        checkWinLoss();
    }

    private void updateLabels() {
        missLabel.setText("Current Misses: " + missCount + "/5");
        strikeLabel.setText("Strikes: " + strikeCount + "/3");
        totalMissLabel.setText("Total Misses: " + totalMisses);
        totalHitLabel.setText("Total Hits: " + totalHits);
    }

    private void checkWinLoss() {
        if (totalHits >= 17) {
            JOptionPane.showMessageDialog(this, "VICTORY! All ships sunk!");
            handleReplay();
        } else if (strikeCount >= 3) {
            JOptionPane.showMessageDialog(this, "GAME OVER! You reached 3 strikes.");
            handleReplay();
        }
    }

    private void handleReplay() {
        int choice = JOptionPane.showConfirmDialog(this, "Would you like to play again?", "Replay?", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            new GameGUI();
        } else {
            System.exit(0);
        }
    }
}