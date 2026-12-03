import java.util.List;

/**
 * Represents Rook the ferryman and the state of his scheduled visit.
 */
public final class RookVisit extends Customer {
    /**
     * Possible outcomes of Rook's card-game encounter.
     */
    public enum Result {
        NONE, WON, LOST, TIED, DECLINED, LOANED
    }

    private final int number;
    private final Result previousResult;
    private int playerCard;
    private int rookCard;

    /**
     * Creates a Rook encounter.
     *
     * @param number visit number
     * @param previousResult Rook's result from the preceding visit
     */
    RookVisit(int number, Result previousResult) {
        super("Rook the Ferryman", CustomerType.TOWNSPERSON, "", List.of());
        this.number = number;
        this.previousResult = previousResult;
    }

    /**
     * Gets this encounter's sequence number.
     *
     * @return visit number
     */
    public int getNumber() {
        return number;
    }

    /**
     * Gets Rook's previous encounter result.
     *
     * @return previous result
     */
    public Result getPreviousResult() {
        return previousResult;
    }

    /**
     * Gets the wager for this visit.
     *
     * @return stake in gold
     */
    public int getStake() {
        return number == 3 ? 10 : 5;
    }

    /**
     * Reports whether cards have been drawn.
     *
     * @return {@code true} after the draw
     */
    public boolean hasDrawn() {
        return playerCard != 0;
    }

    /**
     * Gets the player's drawn card rank.
     *
     * @return card rank, or zero before a draw
     */
    public int getPlayerCard() {
        return playerCard;
    }

    /**
     * Gets Rook's drawn card rank.
     *
     * @return card rank, or zero before a draw
     */
    public int getRookCard() {
        return rookCard;
    }

    /**
     * Records the cards drawn during this encounter.
     *
     * @param playerCard player's rank
     * @param rookCard Rook's rank
     */
    void revealCards(int playerCard, int rookCard) {
        this.playerCard = playerCard;
        this.rookCard = rookCard;
    }
}
