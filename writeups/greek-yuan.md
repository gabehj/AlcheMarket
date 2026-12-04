# AlcheMarket Individual Reflection

Greek Yuan

I worked on AlcheMarket’s customers and dialogue. Our spec allowed unlimited ingredients and separate brewing and serving. In the final game, an ordinary order uses three distinct ingredients, and `brew` delivers it in the same step. That simplified each turn. Stock and prices made it matter which herbs you used and which you saved for the next order.

In Week 10, I thought of separation of concerns in terms of putting classes in the right boxes on a diagram. Duke Lancaster made that concrete. We first pictured him at a fixed spot in line. In the final game, buying Moonpetal after meeting the sales and reputation requirements puts him at the tail of the same FIFO queue. `Game` handles the rule and the payout, and `ConsoleView` displays the result. I could test Duke’s arrival and reward in `EconomyTest` without opening the console.

MVC felt like extra work when I added Rook’s wager and Vale’s two-stage order. Both needed new commands in `Validation` and prompts in `ConsoleView`. For Rook, `Validation` passed `play` to `Game.drawWithRook()`, and the view displayed the cards. If I redrew the system, I’d give encounters a shared interface for actions and results so that adding a visitor would require fewer type checks.

On SlayVT, we asked GenAI for broad suggestions such as using `BattleContext` to group combat state. On UNO, we designed the system first and then used AI to review the design and look for gaps in our tests. We checked its suggestions by reading the code, running JUnit, and playing full games. On AlcheMarket, I used Codex to help implement encounters and investigate why our tests failed after declining a visitor started costing reputation. We kept the penalty, updated the tests, and reran all 62.
