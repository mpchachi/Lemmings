package tp1.logic.lemmingRoles;

import tp1.logic.Direction;
import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.Lemming;
import tp1.view.Messages;

public class WalkerRole extends AbstractRole{
	


	private static final String NAME = "walker";
	private static final String SHORTCUT = "w";
	

	public WalkerRole() {
		super(NAME,SHORTCUT);
	}

	
	public void play(Lemming l) {
		l.pasoDelLemming();
	}

	public String toString(Lemming l) {
		String respuesta = "";
		if(l.getDir() == Direction.RIGHT) {
			respuesta = Messages.LEMMING_RIGHT;
		}else if(l.getDir() == Direction.LEFT) {
			respuesta = Messages.LEMMING_LEFT;
		}else if(l.getDir() == Direction.NONE) {
			respuesta +=Messages.LEMMING_LEFT;
		}
		return respuesta;
	}

	@Override
	public void start(Lemming lemming) {
		
	}

	@Override
	public String getIcon(Lemming l) {
		return this.toString(l);
	}

	@Override
	public boolean matchRole(String name) {
		return name.equals(NAME) || name.equals(SHORTCUT);
	}

	
	
	@Override
	public boolean interactWith(ExitDoor door, Lemming lemming) {
		return true;
	}

	
	public String getName() {
		return "Walker";
	}
}
