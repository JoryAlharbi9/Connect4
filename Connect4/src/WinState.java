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
        // Reset round flags for the next game
        game.setWinner(false);
        game.setTurn(1);
    }
    
    // Lets observers know who won this round
    public int getWinner() {
        return winner;
    }
}