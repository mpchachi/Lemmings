package tp1.control;

import java.util.Arrays;
import java.util.List;

import tp1.execptions.CommandParseException;
import tp1.view.Messages;

public class CommandGenerator {


    private static final List<Command> AVAILABLE_COMMAND = Arrays.asList(new HelpCommand(),
    		new ResetCommand(),new ExitCommand(), new UpdateCommand(), new LoadCommand(), new SetRoleCommand());//Añadir nuevos comandos
    	
    public static Command parse(String[] commandWords) throws CommandParseException{
    	Command comando = null;
            for (Command c: AVAILABLE_COMMAND) {
            	comando = c.parse(commandWords);//entra a cada parse
            	if(comando != null) {
            		return comando;
            	}
            }
            throw new CommandParseException(Messages.UNKNOWN_COMMAND.formatted(commandWords[0]));
    }
    
	public static String commandHelp() {
		StringBuilder commands = new StringBuilder();
		commands.append(Messages.HELP_AVAILABLE_COMMANDS).append(Messages.LINE_SEPARATOR);
		for (Command c: AVAILABLE_COMMAND) {
			commands.append(c.helpText());
		}
		return commands.toString();
	}

	
	
}
