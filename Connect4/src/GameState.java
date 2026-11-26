import java.awt.Color;

// State interface defining state-specific gameplay and UI behaviors
public interface GameState {
    void handleMove(Game game, int col);
    String getTitleText(Game game);
    Color getTitleColor(Game game);
    boolean isGameOver();
    void onEnter(Game game);
}