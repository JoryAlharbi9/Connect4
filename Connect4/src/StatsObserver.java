// Concrete observer that updates the statistics when a game ends
public class StatsObserver extends GameObserver {

    public StatsObserver(Game game) {
        super(game);
        game.attach(this);
    }

    @Override
    public void update() {
        GameState state = game.getState();

        if (state instanceof WinState) {
            int winner = ((WinState) state).getWinner();

            // Update winner statistics
            if (winner == 1) {
                game.incrementP1wins();
            } else {
                game.incrementP2wins();
            }

            // Compare with the previous winner before replacing it
            if (game.getRecentWinner() == winner || game.getGamesPlayed() == 1) {
                game.setStreak(game.getStreak() + 1);
            } else {
                game.setStreak(1);
            }
            game.setRecentWinner(winner);

        } else if (state instanceof DrawState) {
            // Update draw statistics
            game.setRecentWinner(0);
            game.incrementDraws();
        }
    }
}