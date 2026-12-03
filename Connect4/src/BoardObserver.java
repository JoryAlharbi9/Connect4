public class BoardObserver extends GameObserver {
    private final GameFacade facade = new GameFacade();

    public BoardObserver(Game game) {
        super(game);
        game.attach(this);
    }

    @Override
    public void update() {
        facade.refreshBoard();
    }
}
