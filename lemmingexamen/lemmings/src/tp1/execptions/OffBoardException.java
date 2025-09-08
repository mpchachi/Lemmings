package tp1.execptions;

public class OffBoardException extends GameModelException{

	public OffBoardException(String error) {
		super(error);
	}

	public OffBoardException(String error,Throwable cause) {
		super(error, cause);
	}
	
	
}
