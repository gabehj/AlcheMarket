/** Shared setup for tests that advance the queue to reach another feature. */
final class GameTestSupport {
    private GameTestSupport() {
    }

    static void declineForSetup(Game game) {
        int reputation = game.getReputation();
        game.declineCustomer();
        try {
            var field = Game.class.getDeclaredField("player");
            field.setAccessible(true);
            Player player = (Player) field.get(game);
            player.setReputation(reputation);
        }
        catch (ReflectiveOperationException error) {
            throw new AssertionError("Could not restore reputation during test setup", error);
        }
    }
}
