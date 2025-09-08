package tp1.logic.gameobjects;

import tp1.logic.Direction;
import tp1.logic.Game;
import tp1.logic.GameItem;
import tp1.logic.GameObject;
import tp1.logic.GameWorld;
import tp1.logic.LemmingRole;
import tp1.logic.Position;
import tp1.logic.lemmingRoles.DownCaverRole;
import tp1.logic.lemmingRoles.WalkerRole;

public class Lemming extends GameObject{

	private Direction dir = Direction.RIGHT;
	private int fuerzaCaida = 3;
	private int pasos;
	private WalkerRole walker;
	
	private GameWorld game;
	private LemmingRole role;
	private String name = "Lemming";
	
	
	public Lemming(GameWorld game, Position pos) {
		super(pos);
		this.game = game;
		this.walker= new WalkerRole();
		this.role = this.walker;
	}
	
	
	public Lemming(Position pos, Direction dir,int pasos, LemmingRole role, GameWorld game) {
		super(pos);
		this.dir = dir;
		this.pasos = pasos;
		this.role = role;
		this.game = game;
	}
	
	public Lemming() {
		
	}


	public Lemming(Lemming l) {//para la copia profunda
		super(l);
		this.game = l.game;
		this.dir = l.dir;
		this.pasos = l.pasos;
		this.role = l.role;
	}

	public void setPasos(int pasos) {
		this.pasos = pasos;
	}
	
	public Direction getDir() {
		return dir;
	}
	
	public void borraPared() {
        game.borraPared(this.pos.move(Direction.DOWN));
    }
	
	@Override
	public void update() {
		if (isAlive())
		   role.play(this);
	}
	
	public void pasoDelLemming() {
		if(!this.gana(pos)) {//No está en la puerta
			if(!this.hayParedAbajo()) {
	            caidaLemming();//caiga
			}
	        else {//no está volando
	        	deadLemming();//Comprueba si tiene que morir
				if (isAlive()) {
					paso();//si sigue vivo que avance
				}
	        }
        }
	} 
	
	@Override
	public LemmingRole getRole() {
		return this.role;
	}
	
	private void paso() { 
		Position pos = this.pos.move(dir);//la siguiente posicion a la que se movería con su dir
		if (pos.isInBoard() && !game.EsPared(pos)) {//el lemming está dentro del tablero y no tiene pared en la dir a la que va
			this.pos = pos;//establecemos nueva posición
		}
		else {
			this.dir = dir.CambiaDir(this.dir);//como tiene una pared giramos el lemming
		}
	}

	public boolean chequeaInteraccion() {
		return this.game.verificaInteraccion(this);	
	}
	
	
	public boolean gana(Position pos) {
		boolean gana = false;
		 if(chequeaInteraccion()) {
			 isAlive = false;
			    gana = true;
	        	game.actualizaVictoriaoMuerte(true);//contadores
		 }
		  return gana;
	}
	
	public void caidaLemming() {
		Position posDown = this.pos.move(dir.DOWN);//nueva posicion será la de debajo
        this.pos = posDown;
        	this.pasos++;
        if (!this.pos.isInBoard()) {//si al establecerle la nueva pos sale del tablero
        	LemmingMuerto();//matamos al lemming
        }
	}

	public void deadLemming() {
		if(this.pasos >= this.fuerzaCaida) {
			if(hayParedAbajo()) {//si está sobre una pared que muera
				isAlive = false;
				LemmingMuerto();
			}
		}
	}
	
	public boolean hayParedAbajo() {
		Position pos = this.pos.move(dir.DOWN);
		boolean paredAbajo = game.EsPared(pos);
		return paredAbajo;
	}
	
	public void LemmingMuerto() {
		super.muerte();
		game.actualizaVictoriaoMuerte(false);
	}
	
	@Override
	public String getIcon() {
		return role.getIcon(this);
	}

	@Override
	public boolean isSolid() {
		return false;
	}

	public void disableRole() {
		this.role = new WalkerRole();
	}
	
	
	@Override
	public boolean setRole(LemmingRole role) {
		boolean set = true;
		this.role = role;//establecemos nuevo role
		role.start(this);//por si tuviera algo
		return set;
	}
	
	@Override
	public boolean compararRole(LemmingRole role) {
		boolean cambiado = false;
		if(this.role.getName() == role.getName()) {//comparamos roles
			cambiado = true;
		}
		return cambiado;
	}
	

	@Override
	 public boolean receiveInteraction(GameItem other) {
		return other.interactWith(this);
	}

	@Override
	public boolean interactWith(Wall wall) {
		boolean interact = false;
		if(this.role.interactWith(wall, this) && wall.isInPosition(this.pos.move(dir.DOWN))) {
			interact = true;
		}
		return interact;
	}

	@Override
	public boolean interactWith(ExitDoor door) {
		boolean interacciona = false;
		if(this.isInPosition(door.getPos()) && this.role.interactWith(door, this)) {
			interacciona = true;
		}
		return interacciona;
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
	public Lemming creaObjecto(Position pos, Direction dir, LemmingRole role, int pasos,GameWorld game){
		Lemming l1 = new Lemming(pos,dir,pasos,role,game);
		return l1;
	}


	@Override
	public Lemming copy() {
		return new Lemming(this);
	}
	
}

