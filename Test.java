/**
 * Small command-line smoke test for the starter game flow.
 */
public class Test {
    /**
     * Creates a game and verifies that the first starter recipe advances the customer queue.
     *
     * @param args ignored
     * @throws AssertionError if the smoke-test expectations fail
     */
    public static void main(String[] args) {
        Game game = new Game("Paracelsus");
        Customer first = game.currentCustomer();
        Game.Outcome outcome = game.serve(game.starterRecipe());
        if (outcome != Game.Outcome.CORRECT || game.getReputation() != 65
            || game.currentCustomer() == first) {
            throw new AssertionError("Serving the head customer did not advance the game.");
        }
        System.out.println("Served " + first.getName() + "; reputation is " + game.getReputation());
        System.out.println("Next customer: " + game.currentCustomer().getName());
    }
}
