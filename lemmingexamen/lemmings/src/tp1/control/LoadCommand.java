package tp1.control;

import tp1.execptions.CommandExecuteException;
import tp1.execptions.CommandParseException;
import tp1.execptions.GameLoadException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class LoadCommand extends Command{
	
	private String archivo;
	private static String NAME = Messages.COMMAND_LOAD_NAME;
	private static String SHORTCUT = Messages.COMMAND_LOAD_SHORTCUT;
	private static String DETAILS = Messages.COMMAND_LOAD_DETAILS;
	private static String HELP = Messages.COMMAND_LOAD_HELP;
	
	   
	public LoadCommand() {
		super(NAME,SHORTCUT,DETAILS,HELP);
	}

	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException{//hay que poner el new throw del tipo que lanza la funcion
		try {
			game.carga(this.archivo,view);//lee el contenido del archivo
			view.showGame();
		} catch (GameLoadException e) {
			throw new CommandExecuteException(e.getMessage().formatted(this.archivo));
		}
	}

	@Override
	public Command parse(String[] commandWords) throws CommandParseException{
		Command c = null;
		if(commandWords.length == 0 ||!matchCommandName(commandWords[0])) {
			return null;
		}
		if(commandWords.length != 2) {
			throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		}
		if(matchCommandName(commandWords[0])) {
		     c = this;
		    this.archivo = commandWords[1];
		}
		return c;
	}
}

	
	
