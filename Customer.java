import java.util.List;
/**
 * Base type for every person or creature that visits the alchemy counter.
 */
public abstract class Customer {
    private final String name;
    private final CustomerType type;
    private final String desiredPotion;
    private final List<String> clue;

    /**
     * Creates a customer with its identifying information and order clue.
     *
     * @param name customer name
     * @param type customer category
     * @param desiredPotion potion requested from the customer
     * @param clue ingredient clues supplied by the customer
     */
    protected Customer(String name, CustomerType type, String desiredPotion, List<String> clue) {
        this.name = name;
        this.type = type;
        this.desiredPotion = desiredPotion;
        this.clue = List.copyOf(clue);
    }

    /**
     * Gets the customer's display name.
     *
     * @return customer name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the customer's category.
     *
     * @return customer type
     */
    public CustomerType getType() {
        return type;
    }

    /**
     * Gets the potion requested by this customer.
     *
     * @return desired potion name
     */
    public String getDesiredPotion() {
        return desiredPotion;
    }

    /**
     * Gets the customer's recipe clue.
     *
     * @return immutable clue list
     */
    public List<String> getClue() {
        return clue;
    }
}