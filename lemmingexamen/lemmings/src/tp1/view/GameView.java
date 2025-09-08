package tp1.view;

import tp1.logic.GameStatus;

public abstract class GameView {

	protected GameStatus gameStatus;
	
	public GameView(GameStatus gameStatus) {
		this.gameStatus = gameStatus;
	}
	
	// show methods
	public abstract void showWelcome();
	public abstract void showGame();
	public abstract void showEndMessage();
	public abstract void showError(String message);
	public abstract void showMessage(String message);

	// get data from view methods
	public abstract String[] getPrompt();
}
