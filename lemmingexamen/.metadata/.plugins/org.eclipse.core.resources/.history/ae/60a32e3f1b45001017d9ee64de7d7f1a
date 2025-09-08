package tp1.control;

import tp1.execptions.CommandExecuteException;
import tp1.execptions.CommandParseException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public abstract class NoParamsCommand extends Command{//De command heredarán todos los comando que no puedan tener parámetros(Help,Exit,Update...)

	
	public NoParamsCommand(String Nombre, String shortcut, String Details, String Help) {
		super(Nombre, shortcut, Details, Help);
		
	}
	@Override
	public Command parse(String[] commandWords) throws CommandParseException {
	 	if (commandWords.length < 1 || !matchCommandName(commandWords[0]))
	 		return null;
	         
	 	if (commandWords.length == 1 && matchCommandName(commandWords[0]))
	 		return this;
	 	throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
	 }
	
	@Override
	public abstract void execute(GameModel game, GameView view) throws CommandExecuteException;
	
}


