import java.awt.Color;

// Concrete state representing a completed round ending in a draw
public class DrawState implements GameState {

    @Override
    public void handleMove(Game game, int col) {
        // Block further moves once the board ends in a draw
    }

    @Override
    public String getTitleText(Game game) {
        return "DRAW";
    }

    @Override
    public Color getTitleColor(Game game) {
        return Colours.heading;
    }

    @Override
    public boolean isGameOver() {
        return true;
    }

    @Override
    public void onEnter(Game game) {
        // Update draw statistics upon entering the draw state
        game.setRecentWinner(0);
        game.incrementDraws();
    }
}