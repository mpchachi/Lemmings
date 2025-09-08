package tp1.execptions;

public class GameLoadException extends Exception{

	public GameLoadException(String error) {
		super(error);
	}
	
	public GameLoadException(String error,Throwable g) {
		super(error,g);
	}

	
}
