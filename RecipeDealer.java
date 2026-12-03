import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * A visitor that sells potion formulas.
 */
public class RecipeDealer extends Customer {
    private Map<String, List<String>> offers = Map.of();

    /**
     * Creates a recipe dealer.
     */
    public RecipeDealer() {
        super("Recipe Dealer", CustomerType.TOWNSPERSON, "", List.of());
    }

    /**
     * Sets the formulas offered by the dealer.
     *
     * @param offers potion names mapped to formulas
     */
    void setOffers(Map<String, List<String>> offers) {
        this.offers = java.util.Collections.unmodifiableMap(new TreeMap<>(offers));
    }

    /**
     * Gets the formulas currently offered for sale.
     *
     * @return immutable map of potion names to formulas
     */
    public Map<String, List<String>> getOffers() {
        return offers;
    }
}
