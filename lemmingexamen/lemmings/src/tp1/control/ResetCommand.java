package tp1.control;

import tp1.execptions.CommandExecuteException;
import tp1.execptions.CommandParseException;
import tp1.logic.GameModel;
import tp1.view.GameView;
import tp1.view.Messages;

public class ResetCommand extends Command{

	private static final String NAME = Messages.COMMAND_RESET_NAME;
	private static final String SHORTCUT = Messages.COMMAND_RESET_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_RESET_DETAILS;
	private static final String HELP = Messages.COMMAND_RESET_HELP;
	private int level = -1;
	
	
	public ResetCommand() {
		super(NAME, SHORTCUT,DETAILS,HELP);
		
	}
	public ResetCommand(int nivel) {
		super(NAME, SHORTCUT,DETAILS,HELP);
		this.level = nivel;
	}
	

	public void setLevel(int level) {
		this.level = level;
	}
	
	@Override
    public void execute(GameModel game , GameView view) throws CommandExecuteException{
		if(this.level > 2) {
			throw new CommandExecuteException(Messages.INVALID_LEVEL_NUMNER);
		}else {
			boolean show = game.resetear(this.level);
			if(show) {
				view.showGame();	
			}else {
				throw new CommandExecuteException(Messages.UNKNOWN_COMMAND.formatted());
			}
		}
		
	}
	
	protected boolean matchCommand(String Accion) {
		return false;
	}
	
	@Override
	public Command parse(String[] commandWords)  throws CommandParseException{
		if(!matchCommandName(commandWords[0]) || commandWords.length <= 0) {
            return null;
		}
		
		if(commandWords.length > 2) {
			throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		}
		try {
			if(commandWords.length == 1) {//si solo pones r o reset
            	return new ResetCommand(); 
			}else {//has puesto parámetros (reset 2, r 0...)
				int level = Integer.parseInt(commandWords[1]);
        		this.setLevel(level);
  			  	return new ResetCommand(level);	//resetCommand con paraetros
            	}
		}catch(NumberFormatException n) {
			throw new CommandParseException(Messages.INVALID_LEVEL_NUMNER.formatted(commandWords[1]));
		}
	}
	
}
		

        
	

