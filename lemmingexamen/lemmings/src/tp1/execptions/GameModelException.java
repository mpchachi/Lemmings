package tp1.execptions;

public class GameModelException extends Exception{

	public GameModelException(String error,Throwable cause) {
		super(error, cause);
	}

	public GameModelException(String error) {
		super(error);
	}

	
	
}
