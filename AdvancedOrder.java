import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Tier II potion order that requires several component potions
 * to be brewed before the final vessel can be combined.
 */
public final class AdvancedOrder extends Customer {
    private final boolean royalVisit;
    private final List<String> components;
    private final List<List<String>> formulas;
    private final List<Integer> componentCosts = new ArrayList<>();

    /**
     * Creates an advanced order.
     *
     * @param name customer name
     * @param type customer category
     * @param royalVisit whether this is the royal physician encounter
     * @param potion name of the final potion
     * @param components component potions to prepare
     * @param formulas ingredient formulas for each component
     */
    AdvancedOrder(String name, CustomerType type, boolean royalVisit, String potion,
        List<String> components, List<List<String>> formulas) {
        super(name, type, potion, List.of());
        this.royalVisit = royalVisit;
        this.components = List.copyOf(components);
        this.formulas = List.copyOf(formulas);
    }

    /**
     * Reports whether this is Magister Vale's royal visit.
     *
     * @return {@code true} for the royal visit
     */
    public boolean isRoyalVisit() {
        return royalVisit;
    }

    /**
     * Gets the component potions that must be prepared.
     *
     * @return immutable list of component names
     */
    public List<String> getComponents() {
        return components;
    }

    /**
     * Gets the ingredient formula for each component potion.
     *
     * @return immutable formulas in component order
     */
    public List<List<String>> getFormulas() {
        return formulas;
    }

    /**
     * Gets the number of component potions prepared so far.
     *
     * @return prepared component count
     */
    public int getPreparedCount() {
        return componentCosts.size();
    }

    /**
     * Records a prepared component and its ingredient cost.
     *
     * @param cost cost of the ingredients used
     */
    void prepare(int cost) {
        componentCosts.add(cost);
    }

    /**
     * Calculates the total ingredient cost of prepared components.
     *
     * @return sum of component costs
     */
    int ingredientCost() {
        return componentCosts.stream().mapToInt(Integer::intValue).sum();
    }
}
