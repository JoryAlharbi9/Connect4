public class Main {

	// Main class
	public static void main(String[] args) {

		// Observer Pattern: register the observers once at startup
		// StatsObserver updates the statistics, BoardObserver redraws the board
		Game game = Game.getInstance();
		new StatsObserver(game);
		new BoardObserver(game);
		
		// Open the main menu using Facade
		GameFacade gameFacade = new GameFacade();
		gameFacade.showHome(null);

	}

}