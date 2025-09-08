package tp1.logic.lemmingRoles;

import java.util.Arrays;
import java.util.List;

import tp1.execptions.RoleParseException;
import tp1.logic.LemmingRole;
import tp1.logic.Position;
import tp1.view.Messages;

public class LemmingRoleFactory {

	private static final List<LemmingRole> AVAILABLE_ROLES = Arrays.asList(new ParachuterRole(), new WalkerRole(),
			new DownCaverRole()); 
	 
	public static LemmingRole parse(String input) throws RoleParseException{
		String original = input;
		String minúsculas = original.toLowerCase();
		 for (LemmingRole r: AVAILABLE_ROLES) {
				if(r.matchRole(minúsculas)) {
					return r;
				}
		}
		 throw new RoleParseException(Messages.UNKNOWN_ROLE.formatted(input));
	}
	

}
