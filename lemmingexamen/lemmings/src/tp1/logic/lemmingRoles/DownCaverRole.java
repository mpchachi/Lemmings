package tp1.logic.lemmingRoles;

import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.Wall;
import tp1.view.Messages;

public class DownCaverRole extends AbstractRole{

	private static final String NAME = "downcaver";
	private static final String SHORTCUT = "dc";
	
	
	public DownCaverRole() {
		super(NAME,SHORTCUT);
	}
	
	@Override
	public void start(Lemming l) {
		
	}

	public String getName() {
		return "DownCaver";
	}
	
	@Override
	public void play(Lemming l) {
		if(l.chequeaInteraccion()) {
			l.borraPared();//matamos la pared
			l.caidaLemming();//baje el lemming
		}else {
			l.disableRole();//vuelva a walker
			l.update();
		}
	}

	@Override
	public String getIcon(Lemming l) {
		return Messages.LEMMING_DOWN_CAVER;
	}

	@Override
	public boolean matchRole(String name) {
		return name.equals(NAME) || name.equals(SHORTCUT);
	}

	@Override
	public boolean interactWith(Wall wall, Lemming l) {
		boolean interacciona = false;
		if(l.hayParedAbajo()) {//Si no vuela
			interacciona = true;
		}
		return interacciona;
	}


}
