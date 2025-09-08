package tp1.logic;

import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.Wall;

public abstract class GameObject implements GameItem{

	protected Position pos;
	protected boolean isAlive;
	protected Direction dir;
	protected int pasos;
	
	
	public GameObject() {
		
	}
	
	public GameObject(GameObject obj) {
		this.pos = obj.pos;
		this.isAlive = obj.isAlive;
		
	}
	
	public GameObject(Position pos) {
		this.isAlive = true;
		this.pos = pos;
	}
	
	
	public Direction getDir() {
		return dir;
	}


	public void setDir(Direction dir) {
		this.dir = dir;
	}


	public int getPasos() {
		return pasos;
	}


	public void setPasos(int pasos) {
		this.pasos = pasos;
	}

	public boolean isInPosition(Position pos) {
		boolean is = false;
		if(this.pos.equals(pos)) {
			is = true;
		}
		return is;
	}
 	
	public boolean isAlive() {
		return isAlive;
	}
	
	public void setAlive(boolean isAlive) {
		this.isAlive = isAlive;
	}
	
	public void muerte() {
		this.setAlive(false);
	}
	
	public boolean setRole(LemmingRole role) {
		return false;
	}
	
	public abstract void setPos(Position pos);
		


	public LemmingRole getRole() {
		return null;
	}
	


	public abstract String getIcon();
	public abstract void update();
	public abstract boolean isSolid();
	
	public Position getPos() {
		return this.pos;
	}
	
	@Override
	public boolean interactWith(Lemming lemming) {
		return false;
	}

	@Override
	public boolean interactWith(Wall wall) {
		return false;
	}

	@Override
	public boolean interactWith(ExitDoor door) {
		return false;
	}

	@Override
	public boolean isExit() {
		return false;
	}

	public abstract  GameObject copy();
	
	
	public boolean compararRole(LemmingRole role) {
		return false;
	}	
	
	public abstract boolean matchName(String name);
	
	public abstract GameObject creaObjecto(Position pos,Direction dir,LemmingRole role,int pasos,GameWorld game);
	
}