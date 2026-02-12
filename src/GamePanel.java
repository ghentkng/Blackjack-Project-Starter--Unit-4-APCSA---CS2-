import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {

    private Card[][] board;

    // Card display size
    private static final int CARD_WIDTH = 80;
    private static final int CARD_HEIGHT = 110;
    private static final int GAP = 15;

    public GamePanel(Card[][] board) {
        this.board = board;
        setPreferredSize(new Dimension(700, 400));
        setBackground(new Color(0, 120, 0)); // green table
    }

    // Update board when game changes
    public void setBoard(Card[][] board) {
        this.board = board;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (board == null) return;

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {

                int x = GAP + col * (CARD_WIDTH + GAP);
                int y = GAP + row * (CARD_HEIGHT + GAP);

                drawCard(g, board[row][col], x, y);
            }
        }
    }

    // Draw one card
    private void drawCard(Graphics g, Card card, int x, int y) {
if (card == null) return;
        // Card outline
        g.setColor(Color.WHITE);
        g.fillRoundRect(x, y, CARD_WIDTH, CARD_HEIGHT, 15, 15);

        g.setColor(Color.BLACK);
        g.drawRoundRect(x, y, CARD_WIDTH, CARD_HEIGHT, 15, 15);


        // Hidden card (back)
        if (card.isHidden()) {

            g.setColor(Color.BLUE);
            g.fillRoundRect(
                    x + 5, y + 5,
                    CARD_WIDTH - 10,
                    CARD_HEIGHT - 10,
                    10, 10
            );

            g.setColor(Color.WHITE);
            //g.drawString("BACK", x + 25, y + 60);

        }
        // Face-up card
        else {

            String value = card.getValue();
            String suit = card.getSuit();

            String symbol = getSuitSymbol(suit);

            // Red for hearts/diamonds
            if (suit.equals("Hearts") || suit.equals("Diamonds")) {
                g.setColor(Color.RED);
            } else {
                g.setColor(Color.BLACK);
            }

            Font small = new Font("Arial", Font.BOLD, 14);
            Font large = new Font("Arial", Font.BOLD, 32);

            g.setFont(small);
            g.drawString(value + symbol, x + 8, y + 18);

            g.setFont(large);
            g.drawString(symbol, x + 32, y + 65);
        }
    }

    // Convert suit name → symbol
    private String getSuitSymbol(String suit) {

        switch (suit) {
            case "Hearts":
                return "♥";
            case "Diamonds":
                return "♦";
            case "Clubs":
                return "♣";
            case "Spades":
                return "♠";
            default:
                return "?";
        }
    }
}
