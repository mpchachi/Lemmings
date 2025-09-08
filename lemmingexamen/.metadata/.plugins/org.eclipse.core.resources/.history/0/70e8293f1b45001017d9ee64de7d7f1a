package tp1.control;

import tp1.execptions.CommandExecuteException;
import tp1.execptions.CommandParseException;
import tp1.logic.GameModel;
import tp1.view.GameView;

public abstract class Command extends Throwable{//De command heredarán todos los comando que puedan tener parámetros(reset,setRole,load...)

	private final String name;
	private String shortcut;
	private String Details;
	private String Help;
	protected String getName() {return name;}
	
	public Command(String Nombre, String shortcut, String Details, String Help) {
		this.name = Nombre;
		this.shortcut = shortcut;
		this.Details = Details;
		this.Help = Help;
	}
	
	public String getShortcut() {
		return shortcut;
	}

	public String getDetails() {
		return Details;
	}

	public String getHelp() {
		return Help;
	}
	
	 public abstract void execute(GameModel game, GameView view) throws CommandExecuteException;
	public abstract Command parse(String[] parameter) throws CommandParseException;
	
	protected boolean matchCommandName(String name) {
		return getShortcut().equalsIgnoreCase(name) || getName().equalsIgnoreCase(name);//Ignora si es mayuscula o minuscula
	}
	
	public String helpText() {
		return getDetails() + " : " + getHelp() + "\n"; }
	}
	


