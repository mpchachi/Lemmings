package tp1.logic.gameobjects;

import tp1.logic.Direction;
import tp1.logic.GameItem;
import tp1.logic.GameObject;
import tp1.logic.GameWorld;
import tp1.logic.LemmingRole;
import tp1.logic.Position;
import tp1.view.Messages;

public class ExitDoor extends GameObject{
	private String name = "ExitDoor";
	
	
	public ExitDoor() {
		super();
	}
	public ExitDoor(ExitDoor d) {
		//d = this;
		super(d.pos);
	}

	public ExitDoor(Position pos) {
		super(pos);
	}

	public void setPos(Position pos) {
		this.pos = pos;
	}

	@Override
	public void update() {
		
	}

	@Override
	public String getIcon() {
		return Messages.EXIT_DOOR;
	}

	@Override
	public boolean isSolid() {
		return false;
	}

	@Override
	 public boolean receiveInteraction(GameItem other) {
		return other.interactWith(this);
	}

	@Override
	public boolean matchName(String name) {
		return name.equals(this.name);
	}

	@Override
	public ExitDoor creaObjecto(Position pos, Direction dir, LemmingRole role, int pasos,GameWorld game) {
		ExitDoor door = new ExitDoor(pos);
		return door;
	}

	@Override
	public ExitDoor copy() {
		return new ExitDoor(this);
	}

}
