import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class TicTacToe extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];
    boolean playerX = true; // X starts
    JLabel status;

    TicTacToe() {
        setTitle("🎮 Tic Tac Toe");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Status Label
        status = new JLabel("Player X's Turn", SwingConstants.CENTER);
        status.setFont(new Font("Arial", Font.BOLD, 20));
        add(status, BorderLayout.NORTH);

        // Game Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            buttons[i].addActionListener(this);
            panel.add(buttons[i]);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        if (!clicked.getText().equals("")) {
            return;
        }

        if (playerX) {
            clicked.setText("X");
            status.setText("Player O's Turn");
        } else {
            clicked.setText("O");
            status.setText("Player X's Turn");
        }

        if (checkWinner()) {
            JOptionPane.showMessageDialog(this,
                    "🎉 Player " + (playerX ? "X" : "O") + " Wins!");
            resetGame();
            return;
        }

        if (isDraw()) {
            JOptionPane.showMessageDialog(this, "😐 It's a Draw!");
            resetGame();
            return;
        }

        playerX = !playerX;
    }

    boolean checkWinner() {
        int[][] wins = {
                {0,1,2},{3,4,5},{6,7,8},
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}
        };

        for (int[] win : wins) {
            String a = buttons[win[0]].getText();
            String b = buttons[win[1]].getText();
            String c = buttons[win[2]].getText();

            if (!a.equals("") && a.equals(b) && b.equals(c)) {
                return true;
            }
        }
        return false;
    }

    boolean isDraw() {
        for (JButton b : buttons) {
            if (b.getText().equals("")) {
                return false;
            }
        }
        return true;
    }

    void resetGame() {
        for (JButton b : buttons) {
            b.setText("");
        }
        playerX = true;
        status.setText("Player X's Turn");
    }

    public static void main(String[] args) {
        new TicTacToe();
    }
}
