import static org.junit.Assert.*;
 
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

/**
 * Public type PotionTest.
 */
public class PotionTest {
     private static ArrayList<String> recipe(String... ingredients) {
        return new ArrayList<>(List.of(ingredients));
    }
 
        /**
     * Performs the nameOnlyConstructorIsNonPoisonWithNoRecipes operation.
     */

 
    @Test
    public void nameOnlyConstructorIsNonPoisonWithNoRecipes() {
        Potion potion = new Potion("Healing");
 
        assertEquals("Healing", potion.getName());
        assertFalse(potion.isPoison());
        assertTrue(potion.getRecipes().isEmpty());
    }
 
        /**
     * Performs the poisonConstructorSetsPoisonFlag operation.
     */

 
    @Test
    public void poisonConstructorSetsPoisonFlag() {
        Potion poison = new Potion("Poison: Throat-Melter", true);
        Potion notPoison = new Potion("Healing", false);
 
        assertTrue(poison.isPoison());
        assertFalse(notPoison.isPoison());
        assertTrue(poison.getRecipes().isEmpty());
    }
 
        /**
     * Performs the recipesConstructorStoresRecipesAndIsNotPoison operation.
     */

 
    @Test
    public void recipesConstructorStoresRecipesAndIsNotPoison() {
        ArrayList<ArrayList<String>> recipes = new ArrayList<>();
        recipes.add(recipe("A", "B", "C"));
        Potion potion = new Potion("Healing", recipes);
 
        assertEquals("Healing", potion.getName());
        assertFalse(potion.isPoison());
        assertEquals(1, potion.getRecipes().size());
        assertEquals(recipe("A", "B", "C"), potion.getRecipes().get(0));
    }
 
        /**
     * Performs the fullConstructorStoresRecipesAndPoisonFlag operation.
     */

 
    @Test
    public void fullConstructorStoresRecipesAndPoisonFlag() {
        ArrayList<ArrayList<String>> recipes = new ArrayList<>();
        recipes.add(recipe("A", "B", "C"));
        Potion potion = new Potion("Poison: Gamma Explosion", recipes, true);
 
        assertEquals("Poison: Gamma Explosion", potion.getName());
        assertTrue(potion.isPoison());
        assertEquals(1, potion.getRecipes().size());
    }
 
        /**
     * Performs the addRecipeAppendsToRecipes operation.
     */

 
    @Test
    public void addRecipeAppendsToRecipes() {
        Potion potion = new Potion("Healing");
        potion.addRecipe(recipe("A", "B", "C"));
        potion.addRecipe(recipe("A", "B", "D"));
 
        assertEquals(2, potion.getRecipes().size());
        assertEquals(recipe("A", "B", "D"), potion.getRecipes().get(1));
    }
 
        /**
     * Performs the checkRecipeFindsAddedRecipe operation.
     */

 
    @Test
    public void checkRecipeFindsAddedRecipe() {
        Potion potion = new Potion("Healing");
        potion.addRecipe(recipe("A", "B", "C"));
 
        assertTrue(potion.checkRecipe(recipe("A", "B", "C")));
    }
 
        /**
     * Performs the checkRecipeRejectsUnknownRecipe operation.
     */

 
    @Test
    public void checkRecipeRejectsUnknownRecipe() {
        Potion potion = new Potion("Healing");
        potion.addRecipe(recipe("A", "B", "C"));
 
        assertFalse(potion.checkRecipe(recipe("A", "B", "D")));
        assertFalse(potion.checkRecipe(recipe("A", "B")));
    }
 
        /**
     * Performs the checkRecipeIsFalseWhenPotionHasNoRecipes operation.
     */

 
    @Test
    public void checkRecipeIsFalseWhenPotionHasNoRecipes() {
        assertFalse(new Potion("Healing").checkRecipe(recipe("A", "B", "C")));
    }
 
        /**
     * Performs the checkRecipeMatchesAnyOfSeveralRecipes operation.
     */

 
    @Test
    public void checkRecipeMatchesAnyOfSeveralRecipes() {
        Potion potion = new Potion("Healing");
        potion.addRecipe(recipe("A", "B", "C"));
        potion.addRecipe(recipe("D", "E", "F"));
 
        assertTrue(potion.checkRecipe(recipe("D", "E", "F")));
    }
 
        /**
     * Performs the checkRecipeIsOrderSensitive operation.
     */

 
    @Test
    public void checkRecipeIsOrderSensitive() {
        Potion potion = new Potion("Healing");
        potion.addRecipe(recipe("A", "B", "C"));
 
        // Game sorts recipes before lookup, so order is normalized there.
        assertFalse(potion.checkRecipe(recipe("C", "B", "A")));
    }
 
        /**
     * Performs the toStringShowsNamePoisonFlagAndRecipes operation.
     */

 
    @Test
    public void toStringShowsNamePoisonFlagAndRecipes() {
        Potion potion = new Potion("Healing");
        potion.addRecipe(recipe("A", "B", "C"));
 
        assertEquals("Name: Healing\nisPoison: false\nRecipe: [A, B, C]\n", potion.toString());
    }
 
        /**
     * Performs the toStringWithNoRecipesHasNoRecipeLines operation.
     */

 
    @Test
    public void toStringWithNoRecipesHasNoRecipeLines() {
        assertEquals("Name: Healing\nisPoison: false\n", new Potion("Healing").toString());
    }
 
        /**
     * Performs the equalsPotionComparesByNameOnly operation.
     */

 
    @Test
    public void equalsPotionComparesByNameOnly() {
        Potion a = new Potion("Healing");
        Potion b = new Potion("Healing", true);
        Potion c = new Potion("Invisibility");
 
        assertTrue(a.equals(b));
        assertFalse(a.equals(c));
    }
 
        /**
     * Performs the equalsObjectStillUsesIdentity operation.
     */

 
    @Test
    public void equalsObjectStillUsesIdentity() {
        Object a = new Potion("Healing");
        Object b = new Potion("Healing");
 
        assertNotEquals(a, b);
    }
}
