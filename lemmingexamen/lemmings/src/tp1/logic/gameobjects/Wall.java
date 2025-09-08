package tp1.logic.gameobjects;

import tp1.logic.Direction;
import tp1.logic.GameItem;
import tp1.logic.GameObject;
import tp1.logic.GameWorld;
import tp1.logic.LemmingRole;
import tp1.logic.Position;
import tp1.view.Messages;

public class Wall extends GameObject{
	
	private String name = "Wall";
	
	public Wall() {
		
	}
	
	public Wall(Position pos) {
		super(pos);
	}

	public Wall(Wall w) {
		//w = this;
		super(w.pos);
	}

	@Override
	public void update() {
		
	}
	@Override
	public String getIcon() {
		return Messages.WALL;
	}

	@Override
	public boolean isSolid() {
		return true;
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
	public void setPos(Position pos) {
		this.pos = pos;
	}

	@Override
	public GameObject creaObjecto(Position pos, Direction dir, LemmingRole role, int pasos,GameWorld game) {
		Wall w1 = new Wall(pos);
		return w1;
	}

	@Override
	public Wall copy() {
		return new Wall(this);
	}


}
