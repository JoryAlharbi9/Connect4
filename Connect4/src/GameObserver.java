public abstract class GameObserver {
    protected final Game game;

    protected GameObserver(Game game) {
        this.game = game;
    }

    public abstract void update();
}
