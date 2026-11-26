import java.awt.Color;

// Concrete state representing Player 1's active turn
public class Player1TurnState implements GameState {

    @Override
    public void handleMove(Game game, int col) {
        int[][] board = game.getBoard();
        boolean validTurn = false;

        // Drop Player 1's token (1) into the lowest available row in the column
        for (int i = 5; i >= 0; i--) {
            if (board[i][col] == 0) {
                validTurn = true;
                board[i][col] = 1;
                break;
            }
        }

        // Ignore move if the selected column is full
        if (!validTurn) {
            return;
        }

        game.setTurn(game.getTurn() + 1);
        game.checkForWin();

        // Transition to the next state based on game outcome
        if (game.isWinner()) {
            game.setState(new WinState(1));
        } else if (game.isBoardFull()) {
            game.setDraw(true);
            game.setState(new DrawState());
        } else {
            game.setState(new Player2TurnState());
        }
    }

    @Override
    public String getTitleText(Game game) {
        return "PLAYER 1'S TURN";
    }

    @Override
    public Color getTitleColor(Game game) {
        return Colours.red;
    }

    @Override
    public boolean isGameOver() {
        return false;
    }

    @Override
    public void onEnter(Game game) {
        // No special setup required when entering Player 1's turn
    }
}