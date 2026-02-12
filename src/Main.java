import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        // Example board. You can erase these
        Card[][] board = new Card[2][5];
        board[0][0] = new Card("K", "Spades", false);
        board[0][1] = new Card("7", "Hearts", true);

        // Create window
        JFrame frame = new JFrame("Blackjack");
        GamePanel panel = new GamePanel(board);

        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
