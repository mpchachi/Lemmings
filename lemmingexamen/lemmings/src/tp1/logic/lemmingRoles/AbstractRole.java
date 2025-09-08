package tp1.logic.lemmingRoles;

import tp1.logic.GameItem;
import tp1.logic.LemmingRole;
import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.Wall;

public abstract class AbstractRole implements LemmingRole{
	String name,shortcut;
	
	public AbstractRole(String name, String shortcut) {
		this.name = name;
		this.shortcut = shortcut;
	}
	
	@Override
	public String getName() {
		return null;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getShortcut() {
		return shortcut;
	}

	public void setShortcut(String shortcut) {
		this.shortcut = shortcut;
	}

	@Override
	public boolean interactWith(Lemming receiver, Lemming lemming) {
		return false;
	}

	@Override
	public boolean interactWith(Wall wall, Lemming lemming) {
		return false;
	}

	@Override
	public boolean interactWith(ExitDoor door, Lemming lemming) {
		return false;
	}

	@Override
	public boolean receiveInteraction(GameItem other) {
		return false;
	}
	
	
}
