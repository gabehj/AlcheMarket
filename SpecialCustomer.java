import java.util.List;

/**
 * A specially identified customer with a fixed townsperson category.
 */
public class SpecialCustomer extends Customer {
    /**
     * Creates a special customer.
     *
     * @param name customer name
     * @param potion requested potion
     * @param clue ingredient clues
     */
    public SpecialCustomer(String name, String potion, List<String> clue) {
        super(name, CustomerType.TOWNSPERSON, potion, clue);
    }
}
