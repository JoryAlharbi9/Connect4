import java.awt.Color;

// Concrete state representing a completed round with a winner
public class WinState implements GameState {

    // The player who won this round (1 or 2)
    private int winner;

    public WinState(int winner) {
        this.winner = winner;
    }

    @Override
    public void handleMove(Game game, int col) {
        // Block further moves once a player has won
    }

    @Override
    public String getTitleText(Game game) {
        return "PLAYER " + winner + " WINS";
    }

    @Override
    public Color getTitleColor(Game game) {
        if (winner == 2) {
            return Colours.yellow;
        }
        return Colours.red;
    }

    @Override
    public boolean isGameOver() {
        return true;
    }

    @Override
    public void onEnter(Game game) {
        // Update winner statistics
        if (winner == 2) {
            game.incrementP2wins();
        } else {
            game.incrementP1wins();
        }

        // Compare with the previous winner before replacing it
        if (game.getRecentWinner() == winner || game.getGamesPlayed() == 1) {
            game.setStreak(game.getStreak() + 1);
        } else {
            game.setStreak(1);
        }
        game.setRecentWinner(winner);

        // Reset round flags for the next game
        game.setWinner(false);
        game.setTurn(1);
    }
}