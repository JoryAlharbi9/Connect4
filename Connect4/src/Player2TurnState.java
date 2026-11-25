public class Player2TurnState implements GameState {

    @Override
    public void handleMove(Game game, int col) {
        int[][] board = game.getBoard();
        boolean validTurn = false;

        for (int i = 5; i >= 0; i--) {
            if (board[i][col] == 0) {
                validTurn = true;
                board[i][col] = 2;
                break;
            }
        }

        if (!validTurn) {
            return;
        }

        game.setTurn(game.getTurn() + 1);
        game.checkForWin();

        if (game.isWinner()) {
            game.setState(new GameOverState());
        } else if (game.getTurn() == 43) {
            game.setDraw(true);
            game.setState(new GameOverState());
        } else {
            game.setState(new Player1TurnState());
        }
    }
}