import java.util.List;

/**
 * A customer that offers herbs for sale rather than requesting a potion.
 */
public class HerbVendor extends Customer {
    private final List<String> offers;

    /**
     * Creates a herb vendor.
     *
     * @param name vendor name
     * @param offers herbs offered for sale
     */
    public HerbVendor(String name, List<String> offers) {
        super(name, CustomerType.TOWNSPERSON, "", List.of());
        this.offers = List.copyOf(offers);
    }

    /**
     * Performs the getOffers operation.
     */
    public List<String> getOffers() {
        return offers;
    }
}
    /**
     * Gets the herbs offered by this vendor.
     *
     * @return immutable offer list
     */
