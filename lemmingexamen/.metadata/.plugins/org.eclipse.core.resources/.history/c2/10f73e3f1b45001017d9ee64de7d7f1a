package tp1.logic.gameobjects;

import tp1.logic.Direction;
import tp1.logic.GameItem;
import tp1.logic.GameObject;
import tp1.logic.GameWorld;
import tp1.logic.LemmingRole;
import tp1.logic.Position;
import tp1.view.Messages;

public class MetalWall extends GameObject{

	private String name = "MetalWall";
	
	public MetalWall() {
		
	}
	
	public MetalWall(MetalWall m) {
		super(m.pos);
	}
	
	public MetalWall(Position pos) {
		super(pos);
	}

	
	@Override
	public String getIcon() {
		return Messages.METALWALL;
	}

	@Override
	public void update() {
	}

	@Override
	public boolean isSolid() {
		return true;
	}


	@Override
	public boolean receiveInteraction(GameItem other) {
		return false;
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
	public GameObject creaObjecto(Position pos, Direction dir, LemmingRole role, int pasos, GameWorld game) {
		MetalWall mw1 = new MetalWall(pos);
		return mw1;
	}


	@Override
	public MetalWall copy() {
		return new MetalWall(this);
	}

}
