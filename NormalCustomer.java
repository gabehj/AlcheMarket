import java.util.List;

/**
 * A standard potion-buying customer.
 */
public class NormalCustomer extends Customer {
    /**
     * Creates a normal customer.
     *
     * @param name customer name
     * @param type customer category
     * @param desiredPotion requested potion
     * @param clue ingredient clues
     */
    public NormalCustomer(String name, CustomerType type, String desiredPotion, List<String> clue) {
        super(name, type, desiredPotion, clue);
    }
}
