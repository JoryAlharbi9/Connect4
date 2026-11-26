import java.awt.Color;

// Concrete state representing Player 2's active turn
public class Player2TurnState implements GameState {

    @Override
    public void handleMove(Game game, int col) {
        int[][] board = game.getBoard();
        boolean validTurn = false;

        // Drop Player 2's token (2) into the lowest available row in the column
        for (int i = 5; i >= 0; i--) {
            if (board[i][col] == 0) {
                validTurn = true;
                board[i][col] = 2;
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
            game.setState(new WinState(2));
        } else if (game.isBoardFull()) {
            game.setDraw(true);
            game.setState(new DrawState());
        } else {
            game.setState(new Player1TurnState());
        }
    }

    @Override
    public String getTitleText(Game game) {
        return "PLAYER 2'S TURN";
    }

    @Override
    public Color getTitleColor(Game game) {
        return Colours.yellow;
    }

    @Override
    public boolean isGameOver() {
        return false;
    }

    @Override
    public void onEnter(Game game) {
        // No special setup required when entering Player 2's turn
    }
}