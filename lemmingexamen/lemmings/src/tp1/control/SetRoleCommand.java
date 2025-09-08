package tp1.control;

import tp1.execptions.CommandExecuteException;
import tp1.execptions.CommandParseException;
import tp1.execptions.GameParseException;
import tp1.execptions.OffBoardException;
import tp1.logic.GameModel;
import tp1.logic.LemmingRole;
import tp1.logic.Position;
import tp1.logic.lemmingRoles.LemmingRoleFactory;
import tp1.view.GameView;
import tp1.view.Messages;

public class SetRoleCommand extends Command{

	private static final String NAME = Messages.COMMAND_SET_ROLE_NAME;
	private static final String SHORTCUT = Messages.COMMAND_SET_ROLE_SHORTCUT;
	private static final String DETAILS = Messages.COMMAND_SET_ROLE_DETAILS;
	private static final String HELP = Messages.COMMAND_SET_ROLE_HELP;
	private int fila, col;
	private LemmingRole role;

	public SetRoleCommand() {
		super(NAME,SHORTCUT,DETAILS,HELP);
	}

	public SetRoleCommand(int fila, int col,LemmingRole role) {
		super(NAME,SHORTCUT,DETAILS,HELP);
		this.fila = fila;
		this.col = col;
		this.role = role;
	}
	@Override
	public void execute(GameModel game, GameView view) throws CommandExecuteException{
		Position pos = new Position(this.fila, this.col - 1);//-1 para poder poner la col exacta por pantalla
		try {
			if(!game.rol(this.role,pos)) {//Comprueba que la pos este en el tablero y devuelve si ha podido setearse el rol
				throw new CommandExecuteException(Messages.NO_LEMMINGS.formatted(this.fila,this.col - 1) + Messages.NO_ADMITS_ROLE.formatted( this.role.getName()));
			}else {
				view.showGame();
			}
		}catch (OffBoardException obe) {
			throw new CommandExecuteException(Messages.ERROR_COMMAND_EXECUTE, obe);
		}
	}
	
	public int cambiar(String n) {
		String variableEnt = n;
		Character x = variableEnt.charAt(0);//convertimos a char el string en su pos 0
		int fila = x - 'A';
		return fila;
	}	
	
	@Override
	public Command parse(String[] commandWords)  throws CommandParseException{
		if(commandWords.length >= 1 && !matchCommandName(commandWords[0]) || commandWords.length == 0) {
			return null;
		}
		if(commandWords.length !=4) {
			throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		}	
		try {
	           this.col = Integer.parseInt(commandWords[3]);//Un string que sea un numero(en num) lo devuelve como entero
	           this.fila = cambiar(commandWords[2]);
	           this.role = LemmingRoleFactory.parse(commandWords[1]);
	           return new SetRoleCommand(this.fila,this.col, this.role);
		}catch(GameParseException ge) {
			throw new CommandParseException(Messages.INVALID_COMMAND_PARAMETERS,ge);
		}catch (NumberFormatException e) {
		 	throw new CommandParseException(Messages.INVALID_POSITION.formatted
		 	 		(Messages.POSITION.formatted(this.fila, this.col)));
		 }
	}
}
