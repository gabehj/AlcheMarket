import java.util.HashMap;
import java.util.ArrayList;
/**
 * Stores player identity, reputation, and learned potion recipes.
 */
public class Player {
    private String name;
    private int reputation = 0;
    //private int money = 100;
    private HashMap<String, ArrayList<ArrayList<String>>> savedRecipes = new HashMap<>();

    // CONSTRUCTOR
    /**
     * Creates a player.
     *
     * @param name player name
     */
    Player(String name) {
        this.name = name;
        this.reputation = 0;
    }

    // Resets recipe knowledge of player at start of new game
    /**
     * Clears all learned recipes.
     */
    public  void forgetRecipes() {
        savedRecipes = new HashMap<>();
    }

    // Adds recipe to player's history
    /**
     * Records a potion recipe if it is not already known.
     *
     * @param potionName potion name
     * @param recipe ingredient recipe
     */
    public void saveRecipe(String potionName, ArrayList<String> recipe) {
        // Get old recipes for given potion
        ArrayList<ArrayList<String>> oldRecipes = savedRecipes.get(potionName);
        if (oldRecipes == null) oldRecipes = new ArrayList<>();

        // Add new recipe and update saved recipes
        if (!oldRecipes.contains(recipe)) {
            oldRecipes.add(recipe);
        }
        savedRecipes.put(potionName, oldRecipes);
    }

    // GETTERS

    /**
     * Gets all recipes learned by the player.
     *
     * @return mutable recipe map
     */
    public HashMap<String, ArrayList<ArrayList<String>>> getSavedRecipes() {
        return savedRecipes;
    }

    /**
     * Gets the player name.
     *
     * @return player name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Gets the player's reputation.
     *
     * @return reputation value
     */
    public int getReputation() {
        return reputation;
    }

    // SETTERS

    /**
     * Sets the player's reputation.
     *
     * @param reputation new reputation
     */
    public void setReputation(int reputation) {
        this.reputation = reputation;
    }

    /**
     * Adds to the player's reputation.
     *
     * @param amount reputation increase
     */
    public void increaseReputation(int amount) {
        this.reputation += amount;
    }

    /**
     * Performs the decreaseReputation operation.
     */
    public void decreaseReputation(int amount) {
        this.reputation -= amount;
    }



    // public int getMoney() {
    //     return money;
    // }

    // public void addMoney(int amount) {
    //     money += amount;
    // }

    // public boolean spendMoney(int amount) {
    //     if (money >= amount) {
    //         money -= amount;
    //         return true;
    //     }

    //     return false;
    // }
}

    /**
     * Subtracts from the player's reputation.
     *
     * @param amount reputation decrease
     */
