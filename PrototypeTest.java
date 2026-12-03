import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import org.junit.Test;

/**
 * Public type PrototypeTest.
 */
public class PrototypeTest {
        /**
     * Performs the modelCompletesTheDailyQueueWithoutAView operation.
     */

    @Test
    public void modelCompletesTheDailyQueueWithoutAView() {
        Game game = new Game("Tester", 15L);
        Customer first = game.currentCustomer();
        List<String> recipe = game.starterRecipe();
        List<String> reversed = List.of(recipe.get(2), recipe.get(1), recipe.get(0));
        assertEquals(Game.Outcome.CORRECT, game.serve(reversed));
        assertEquals(65, game.getReputation());
        assertNotSame(first, game.currentCustomer());
        while (!game.isDayClosed()) {
            game.declineCustomer();
        }
        assertFalse(game.isOver());
        assertEquals(65, game.getReputation());
        assertThrows(NoSuchElementException.class, () -> game.serve(recipe));
    }

        /**
     * Performs the controllerRejectsScopeInputsThenRunsToCompletion operation.
     */


    @Test
    public void controllerRejectsScopeInputsThenRunsToCompletion() {
        Game game = new Game("Tester", 15L);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ConsoleView view = new ConsoleView(new Scanner(new StringReader("")),
            new PrintStream(output, true, StandardCharsets.UTF_8));
        Validation controller = new Validation(game, view);
        Customer first = game.currentCustomer();
        String locked = game.getIngredientNames().stream()
            .filter(name -> !game.getAvailableIngredients().contains(name))
            .findFirst().orElseThrow();
        for (String badInput : List.of("", "unknown", "brew", "brew 1",
            "brew 1,2", "brew 1,2,3,4", "brew -1,2,3", "brew 999,2,3",
            "brew 99999999999999999999,2,3", "brew abc,2,3",
            "brew Mandrak Root,2,3", "brew 1,1,2",
            "brew " + locked + ",2,3")) {
            output.reset();
            assertTrue(badInput, controller.processLine(badInput));
            assertTrue(badInput, output.toString(StandardCharsets.UTF_8).contains("Invalid"));
            assertSame(first, game.currentCustomer());
            assertEquals(50, game.getReputation());
        }
        String brew = "brew " + String.join(",", game.starterRecipe());
        int expectedGold = game.getGold() + game.potionPrice(game.starterRecipe());
        assertTrue(controller.processLine(brew));
        while (!game.isDayClosed()) {
            assertTrue(controller.processLine("d"));
        }
        assertTrue(output.toString(StandardCharsets.UTF_8).contains("DAY 1 CLOSED"));
        output.reset();
        assertTrue(controller.processLine("brew 1,2,3"));
        assertTrue(output.toString(StandardCharsets.UTF_8).contains("Press Enter for the next day"));
        assertEquals(1, game.getDay());
        assertEquals(expectedGold, game.getGold());
        assertTrue(controller.processLine(""));
        assertEquals(2, game.getDay());
        assertEquals(expectedGold, game.getGold());
        assertEquals(65, game.getReputation());
    }

        /**
     * Performs the malformedPurchasesLeaveTheHerbalistAndStockInPlace operation.
     */


    @Test
    public void malformedPurchasesLeaveTheHerbalistAndStockInPlace() {
        Game game = new Game("Tester", 0L);
        game.declineCustomer();
        Customer vendor = game.currentCustomer();
        String herb = game.vendorOffers().get(0);
        int stock = game.stockOf(herb);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Validation controller = new Validation(game, new ConsoleView(new Scanner(""),
            new PrintStream(output, true, StandardCharsets.UTF_8)));
        for (String input : List.of("buy", "buy 0 1", "buy 999 1", "buy 1 -1", "buy a 2",
            "buy 1 9999999999999999", "buy 1 9999", "haggle 17")) {
            output.reset();
            assertTrue(controller.processLine(input));
            assertTrue(input, output.toString(StandardCharsets.UTF_8).contains("Invalid selection"));
            assertSame(vendor, game.currentCustomer());
            assertEquals(stock, game.stockOf(herb));
            assertEquals(30, game.getGold());
            assertEquals(50, game.getReputation());
        }
    }

        /**
     * Performs the poisonEndsGameAndFurtherServiceLeavesStateUnchanged operation.
     */


    @Test
    public void poisonEndsGameAndFurtherServiceLeavesStateUnchanged() {
        Game game = new Game("Tester", 0L);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ByteArrayOutputStream modelOutput = new ByteArrayOutputStream();
        ConsoleView view = new ConsoleView(new Scanner(""),
            new PrintStream(output, true, StandardCharsets.UTF_8));
        Validation controller = new Validation(game, view);

        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(modelOutput, true, StandardCharsets.UTF_8)) {
            System.setOut(captured);
            assertFalse(controller.processLine("brew 1,2,4"));
        }
        finally {
            System.setOut(original);
        }
        assertEquals(0, modelOutput.size());
        String result = output.toString(StandardCharsets.UTF_8);
        assertTrue(result.contains("The brew was poison."));
        assertTrue(result.contains("E X E C U T I O N"));
        assertTrue(game.isOver());
        assertEquals(0, game.getReputation());

        Customer next = game.currentCustomer();
        int discoveries = game.getDiscoveredPotionCount();
        output.reset();
        assertThrows(IllegalStateException.class, () -> game.serve(game.starterRecipe()));
        assertFalse(controller.processLine("brew 1,2,3"));
        assertTrue(output.toString(StandardCharsets.UTF_8).contains("The game has ended."));
        assertSame(next, game.currentCustomer());
        assertEquals(0, game.getReputation());
        assertEquals(discoveries, game.getDiscoveredPotionCount());
    }

        /**
     * Performs the modelRejectsInvalidSelectionsWithoutServing operation.
     */


    @Test
    public void modelRejectsInvalidSelectionsWithoutServing() {
        Game game = new Game("Tester", 15L);
        Customer first = game.currentCustomer();
        assertThrows(IllegalArgumentException.class, () -> game.serve(null));
        assertThrows(IllegalArgumentException.class, () -> game.serve(List.of("Unknown")));
        assertThrows(IllegalArgumentException.class, () ->
            game.serve(java.util.Collections.nCopies(6, game.starterRecipe().get(0))));
        assertThrows(IllegalArgumentException.class, () -> game.serve(List.of(
            game.starterRecipe().get(0), game.starterRecipe().get(1), "Unknown")));
        assertSame(first, game.currentCustomer());
        assertEquals(50, game.getReputation());
        assertEquals(1, game.getDiscoveredPotionCount());
    }
}
