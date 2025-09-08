package tp1.logic.lemmingRoles;

import tp1.logic.gameobjects.Lemming;
import tp1.view.Messages;

public class ParachuterRole extends AbstractRole{
	


	private static final String NAME = "parachuter";
	private static final String SHORTCUT = "p";

	public ParachuterRole() {
		super(NAME,SHORTCUT);
	}

	

	@Override
	public void play(Lemming l) {
		if(!l.hayParedAbajo()) {//Si está volando Se activa el rol
			l.setPasos(0);
			l.caidaLemming();
		}else {//Se desactiva el roll
			l.disableRole();
			l.update();
		}
	}
	
	public String getName() {
		return "Parachuter";
	}
	@Override
	public String getIcon(Lemming lemming) {
		return Messages.LEMMING_PARACHUTE;
	}
	
	@Override
	public boolean matchRole(String name) {
		return name.equals(NAME) || name.equals(SHORTCUT);
	}



	@Override
	public void start(Lemming l) {
		// TODO Auto-generated method stub
		
	}

}
