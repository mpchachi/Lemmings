package tp1.execptions;

public class CommandException extends Exception{//Es la padre

	public CommandException(String error) {
		super(error);
	}

	public CommandException(String error, Throwable cause) {
		super(error, cause);
	}
	
}
