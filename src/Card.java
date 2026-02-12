public class Card {

    private String value;   // "A", "2"..."10","J","Q","K"
    private String suit;    // "Hearts", "Diamonds", "Clubs", "Spades"
    private boolean hidden;

    public Card(String value, String suit, boolean hidden) {
        this.value = value;
        this.suit = suit;
        this.hidden = hidden;
    }

    public String getValue() {
        return value;
    }

    public String getSuit() {
        return suit;
    }

    public boolean isHidden() {
        return hidden;
    }

    public void setHidden(boolean hidden) {
        this.hidden = hidden;
    }

    // Helpful for debugging
    public String toString() {
        if (hidden) {
            return "Hidden Card";
        }
        return value + " of " + suit;
    }
}
