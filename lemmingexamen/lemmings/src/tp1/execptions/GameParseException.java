package tp1.execptions;

public class GameParseException extends GameModelException{

	public GameParseException(String error, Throwable cause) {
		super(error, cause);
	}

	public GameParseException(String error) {
		super(error);
	}
	
}
