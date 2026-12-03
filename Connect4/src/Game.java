
// ************************ MY REPO ************************
// Import packages
import java.util.*;

public class Game {

	// 1- Singleton Instance Variable
	private static Game instance;

	// 2- Private Game Variables (Encapsulation)
	private int turn = 1;
	private boolean winner = false;
	private int streak = 0;
	private int recentWinner = 0;
	private boolean draw = false;
	private int[][] board = new int[6][7];
	private int p1wins = 0;
	private int p2wins = 0;
	private int draws = 0;
	private int gamesPlayed = 0;

	// Observer Pattern: registered observers
	private final List<GameObserver> observers = new ArrayList<>();

	public void attach(GameObserver observer) {
		if (!observers.contains(observer)) {
			observers.add(observer);
		}
	}

	private void notifyObservers() {
		for (GameObserver observer : observers) {
			observer.update();
		}
	}
	
	// State Pattern variable
	private GameState currentState;

	// 3- Private Constructor
	private Game() {
		this.currentState = new Player1TurnState();
	}

	// 4- Global Access Point
	public static Game getInstance() {
		if (instance == null) {
			instance = new Game();
		}
		return instance;
	}

	// State Getters and Setters
	public GameState getState() {
		return currentState;
	}

	public void setState(GameState state) {
		this.currentState = state;
		if (this.currentState != null) {
			this.currentState.onEnter(this);
		}
	}

	// 5- Getters and Setters
	public int getTurn() { return turn; }
	public void setTurn(int turn) { this.turn = turn; }

	public boolean isWinner() { return winner; }
	public void setWinner(boolean winner) { this.winner = winner; }

	public int getStreak() { return streak; }
	public void setStreak(int streak) { this.streak = streak; }

	public int getRecentWinner() { return recentWinner; }
	public void setRecentWinner(int recentWinner) { this.recentWinner = recentWinner; }

	public boolean isDraw() { return draw; }
	public void setDraw(boolean draw) { this.draw = draw; }

	public int[][] getBoard() { return board; }
	public void setBoard(int[][] board) { this.board = board; }

	public int getP1wins() { return p1wins; }
	public void incrementP1wins() { this.p1wins++; }

	public int getP2wins() { return p2wins; }
	public void incrementP2wins() { this.p2wins++; }

	public int getDraws() { return draws; }
	public void incrementDraws() { this.draws++; }

	public int getGamesPlayed() { return gamesPlayed; }
	public void incrementGamesPlayed() { this.gamesPlayed++; }

	// Check if all cells on the 6x7 board are occupied
	public boolean isBoardFull() {
		for (int r = 0; r < 6; r++) {
			for (int c = 0; c < 7; c++) {
				if (board[r][c] == 0) {
					return false;
				}
			}
		}
		return true;
	}

	// Reset the board matrix and state for a new game
	public void resetBoard() {
		this.board = new int[6][7];
		this.winner = false;
		this.draw = false;
		this.turn = 1;
		this.currentState = new Player1TurnState();
	}

	// Delegate turn handling to the current state
	public void setColumnNumber(int col) {
		if (currentState != null) {
			currentState.handleMove(this, col - 1);
		}
		// Notify observers after handling the move attempt
		notifyObservers();
	}

	// Check if someone has won
	public void checkForWin() {
		// Vertical check
		for (int c = 0; c < 7; c++) {
			for (int r = 0; r < 3; r++) {
				if (board[r][c] != 0 && board[r][c] == board[r + 1][c] && board[r][c] == board[r + 2][c]
						&& board[r][c] == board[r + 3][c]) {
					winner = true;
				}
			}
		}

		// Horizontal check
		for (int r = 0; r < 6; r++) {
			for (int c = 0; c < 4; c++) {
				if (board[r][c] != 0 && board[r][c] == board[r][c + 1] && board[r][c] == board[r][c + 2]
						&& board[r][c] == board[r][c + 3]) {
					winner = true;
				}
			}
		}

		// Diagonal, bottom right to top left, check
		for (int row = 0; row < 3; row++) {
			for (int col = 0; col < 4; col++) {
				if (board[row][col] != 0 && board[row][col] == board[row + 1][col + 1]
						&& board[row][col] == board[row + 2][col + 2] && board[row][col] == board[row + 3][col + 3]) {
					winner = true;
				}
			}
		}

		// Diagonal, bottom left to top right, check
		for (int r = 3; r < 6; r++) {
			for (int c = 0; c < 4; c++) {
				if (board[r][c] != 0 && board[r][c] == board[r - 1][c + 1] && board[r][c] == board[r - 2][c + 2]
						&& board[r][c] == board[r - 3][c + 3]) {
					winner = true;
				}
			}
		}
	}
}