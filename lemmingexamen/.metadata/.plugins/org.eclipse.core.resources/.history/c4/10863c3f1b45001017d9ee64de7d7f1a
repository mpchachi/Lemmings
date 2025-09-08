package tp1.logic;

import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.Wall;

public interface LemmingRole {
	
	public void start( Lemming l);
	public void play( Lemming l);
	public String getIcon( Lemming l);
	public boolean matchRole(String name);
	public String getName();
	
	public boolean interactWith(Lemming receiver, Lemming lemming);
	public boolean interactWith(Wall wall, Lemming lemming);
	public boolean interactWith(ExitDoor door, Lemming lemming);
	public boolean receiveInteraction(GameItem other);
	
}
