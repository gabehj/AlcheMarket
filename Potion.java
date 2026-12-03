import java.util.ArrayList;

/**
 * Represents a discovered potion and the recipes that produce it.
 */
public class Potion {
    private String name;
    private ArrayList<ArrayList<String>> recipes;
    private boolean poison;

    // CONSTRUCTORS

    /**
     * Creates a non-poison potion with no recipes.
     *
     * @param name potion name
     */
    public Potion(String name) {
        this.name = name;
        this.recipes = new ArrayList<>();
        this.poison = false;
    }

    /**
     * Creates a potion with the given poison status.
     *
     * @param name potion name
     * @param poison whether the potion is poisonous
     */
    public Potion(String name, boolean poison) {
        this.name = name;
        this.recipes = new ArrayList<>();
        this.poison = poison;
    }
    
    /**
     * Creates a non-poison potion with known recipes.
     *
     * @param name potion name
     * @param recipes recipes that produce the potion
     */
    public Potion(String name, ArrayList<ArrayList<String>> recipes) {
        this.name = name;
        this.recipes = recipes;
        this.poison = false;
    }

    /**
     * Creates a potion with recipes and poison status.
     *
     * @param name potion name
     * @param recipes recipes that produce the potion
     * @param poison whether the potion is poisonous
     */
    public Potion(String name, ArrayList<ArrayList<String>> recipes, boolean poison) {
        this.name = name;
        this.recipes = recipes;
        this.poison = poison;
    }

    // METHODS

    /**
     * Adds a recipe to this potion.
     *
     * @param recipe ordered ingredient list
     */
    public void addRecipe(ArrayList<String> recipe) {
        recipes.add(recipe);
    }
    
    /**
     * Checks whether an ingredient list matches a known recipe.
     *
     * @param ingredients ingredient list to check
     * @return {@code true} if a recipe matches
     */
    public boolean checkRecipe(ArrayList<String> ingredients) {
        boolean match = false;
        for (ArrayList<String> recipe: recipes) {
            if (recipe.equals(ingredients)) match = true;
        }
        return match;                
    }

    /**
     * Returns a multiline textual description of this potion.
     *
     * @return potion details
     */
    public String toString() {
        String m = "Name: " + getName();
        m += "\nisPoison: " + isPoison();
        for (ArrayList<String> recipe: getRecipes()) {
            m += "\nRecipe: " + recipe;
        }
        return m + "\n";
    }

    /**
     * Compares two potions by name.
     *
     * @param other potion to compare
     * @return {@code true} if names match
     */
    public boolean equals(Potion other) {
        return (getName().equals(other.getName()));
    }

    // GETTERS

    /**
     * Reports whether this potion is poisonous.
     *
     * @return {@code true} if poisonous
     */
    public boolean isPoison() {
        return poison;
    }

    /**
     * Gets the potion name.
     *
     * @return potion name
     */
    public String getName() {
        return name;
    }

    /**
     * Performs the getRecipes operation.
     */
    public ArrayList<ArrayList<String>> getRecipes() {
        return recipes;
    }
}
    /**
     * Gets this potion's known recipes.
     *
     * @return mutable recipe list
     */
