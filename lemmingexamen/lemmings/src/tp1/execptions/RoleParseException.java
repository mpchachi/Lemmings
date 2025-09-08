package tp1.execptions;

public class RoleParseException extends GameParseException{

	public RoleParseException(String error) {
		super(error);
	}
	
	public RoleParseException(String error,Throwable causa) {
		super(error,causa);
	}

	
}
