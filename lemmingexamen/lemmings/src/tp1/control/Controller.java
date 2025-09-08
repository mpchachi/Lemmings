package tp1.control;

import tp1.execptions.CommandException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class Controller {
	private GameModel gameModel;
	private GameView view;
	
	public Controller(GameModel game, GameView view) {
		this.gameModel = game;
		this.view = view;
	}
	
	public void run() {
			String[] words = null;
			view.showWelcome();
			view.showGame();
			while (!gameModel.isFinished()) {
				words = view.getPrompt();
		 		try { 
		 			Command command = CommandGenerator.parse(words);
				if (command != null)
					command.execute(this.gameModel, view);
				else 
					view.showError(Messages.UNKNOWN_COMMAND.formatted(words[0])); }
		 		catch (CommandException e) {
		 			view.showError(e.getMessage());
		 			Throwable cause = e.getCause();
		 			if (cause != null) 
		 			  view.showError(cause.getMessage().formatted(words[0]));
		 			view.showMessage(Messages.EMPTY);
		 		}
		 		
		 	}
			view.showEndMessage();
			
		}
}