package tp1.logic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import tp1.execptions.FileConfigException;
import tp1.execptions.GameLoadException;
import tp1.execptions.OffBoardException;
import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.MetalWall;
import tp1.logic.gameobjects.Wall;
import tp1.logic.lemmingRoles.ParachuterRole;
import tp1.view.GameView;
import tp1.view.Messages;

public class Game implements GameModel, GameStatus, GameWorld{

	private GameObjectContainer container;
	public static final int DIM_X = 10;
	public static final int DIM_Y = 10;
	private int nivelJuego;
	private boolean exit = false;
	private int LemmingGanados;
	private int LemmingMuertos;
	private int NlemmingsToWin;
	private int numLemmings;
	private int contadorDePartidas;
	private GameConfiguration conf = FileGameConfiguration.NONE;
	
	public Game(int nLevel) {
		if(nLevel == 1) {
			initGame1();
			setNivelJuego(nLevel);
		}else if(nLevel == 2){
			initGame2();
			setNivelJuego(nLevel);
		}else {
			nLevel = 0;
			initGame0();
			setNivelJuego(nLevel);
		}
	}
	
	public Game() {
		
	}
	
	public int getNivelJuego() {
		return nivelJuego;
	}
	public void setNivelJuego(int nivelJuego) {
		this.nivelJuego = nivelJuego;
	}
	public int getCycle() {
		return contadorDePartidas++;
	}
	
	public int numLemmingsExit() {
		return LemmingGanados;
	}

	public int numLemmingsToWin() {
		return NlemmingsToWin;
	}
	
	public int numLemmingsInBoard() {
		return numLemmings;
	}

	public int numLemmingsDead() {
		return LemmingMuertos;
	}
	
	@Override
	public LemmingRole getRole(LemmingRole role) {
		return role;
	}
	
	public boolean rol(LemmingRole role,Position pos) throws OffBoardException{
		if(!pos.isInBoard()) {//esta fuera del tablero
			throw new OffBoardException(Messages.ERROR_OUT_BOARD.formatted(pos.getRow(),pos.getCol()));
		}
		return container.role(role, pos);
	}

	public boolean isFinished() {
		boolean fin = false;
		int nLemmings = 0;
     	nLemmings = numLemmingsInBoard();
     	if(nLemmings == 0 || this.exit) {
    	 	fin = true;
     	}
     	return fin;
	}
	
	public void exit() {
		this.exit = true;
	}
	
	public String positionToString(int col, int row) {
		String respuesta =Messages.EMPTY;
		Position pos = new Position(row, col);
		respuesta = container.pintaTablero(pos);
		return respuesta;
	}
	
	public void update() {
		container.update();
	}
	
	public void actualizaVictoriaoMuerte(boolean vivo) {
		if(vivo) {//si entra true, lemming ha ganado
			this.LemmingGanados++;
			this.numLemmings--;
		}else {//si es false, lemming ha muerto
			this.LemmingMuertos++;
			this.numLemmings--;
		}
	}
	
	public boolean EsPared(Position pos) {
		return container.Solid(pos);
	}
	
	public boolean verificaInteraccion(GameItem obj) {
		return container.receiveInteractionsFrom(obj);
	}
	
	public boolean playerWins() {
		boolean victoria = false;
		if(this.numLemmings == 0) {
			if(LemmingGanados >= NlemmingsToWin) {
				victoria = true;
			}
		}
		return victoria;
	}

	public boolean playerLooses() {
		boolean victoria = false;
		if(this.numLemmings == 0) {
			if(LemmingGanados < NlemmingsToWin) {
				victoria = true;
			}
		}
		return victoria;
	}
	public void iniciaRol(LemmingRole role, Position pos) {
		container.initRole(role, pos);
	}

	public String help() {
		return Messages.HELP;
	}
	
	
	public void borraPared(Position pos) {
        container.borrarP(pos);
    }

	@Override
	public boolean resetear(int level) {
		boolean dibuja = true;
		if (conf == FileGameConfiguration.NONE) {
			// inicialización estándar 
			if(level == -1) {//quiere decir que no hay numero por parametro, simplemente reset
				if(this.getNivelJuego() == 0) {//si estábamos en el 0 reseteamos el 0
					initGame0();
				}else if (this.getNivelJuego() == 1){
					initGame1();
				}else {
					initGame2();
				}
			}else if(level == 0){
				initGame0();
			}else if(level == 1){
				initGame1();
			}else if(level == 2){
				initGame2();
			}else {
				dibuja = false;
			}
		} else {// inicialización usando conf
			this.contadorDePartidas = conf.getCycle();
			this.LemmingGanados = conf.numLemmingsExit();
			this.LemmingMuertos = conf.numLemmingsDead();
			this.NlemmingsToWin = conf.numLemmingsToWin();
			this.numLemmings = conf.numLemmingsInBoard();
			this.container = conf.getGameObjects();
		}
		return dibuja;
	}
	
	public void carga(String archivo, GameView view) throws GameLoadException {
		  String archivo1 = archivo +".txt";
		  try {
			  FileGameConfiguration file = new FileGameConfiguration(archivo1, this);
			  file.loadFileConfiguration();
			  conf = file;
			  this.numLemmings = file.numLemmingsInBoard();
			  this.NlemmingsToWin = file.numLemmingsToWin();
			  this.LemmingMuertos = file.numLemmingsDead();
			  this.LemmingGanados = file.numLemmingsExit();
			  this.contadorDePartidas = file.getCycle();
			  this.container = file.getGameObjects();	
		  }catch(IndexOutOfBoundsException d) {
			  throw new GameLoadException(d.getMessage());
		  }catch(FileConfigException f) {
			view.showError(Messages.INVALID_FILE_CONFIGURATION.formatted(archivo));
			throw new GameLoadException(f.getMessage());
		  }
	}
	
	@Override
	public void guardar(ArrayList<GameObject> gameObjects) {
		container.guarda(gameObjects);
	}

	public void reiniciaJuego() {
		 container = new GameObjectContainer();
	     LemmingGanados = 0;
	     LemmingMuertos = 0;
	     NlemmingsToWin = 2;
	     numLemmings = 0;
	     contadorDePartidas = 0;
	}

	public void initGame0() {
	       this.reiniciaJuego();
	   
	        container.add(new Lemming(this, new Position( 0, 9)));
	        this.numLemmings++;
	        container.add(new Lemming(this, new Position( 3, 2)));
	        this.numLemmings++;
	        container.add(new Lemming(this, new Position( 8, 0)));
	        this.numLemmings++;
	        
	        container.add(new Wall(new Position(1,8)));
	        container.add(new Wall(new Position(1,9)));
	        container.add(new Wall(new Position(4,2)));
	        container.add(new Wall(new Position(4,3)));
	        container.add(new Wall(new Position(4,4)));
	        container.add(new Wall(new Position(5,7)));
	        container.add(new Wall(new Position(8,8)));
	        container.add(new Wall(new Position(6,4)));
	        container.add(new Wall(new Position(6,5)));
	        container.add(new Wall(new Position(6,6)));
	        container.add(new Wall(new Position(6,7)));
	        container.add(new Wall(new Position(9,0)));
	        container.add(new Wall(new Position(9,1)));
	        container.add(new Wall(new Position(9,8)));
	        container.add(new Wall(new Position(9,9)));

	        container.add(new ExitDoor(new Position(5, 4)));

	    }
		public void initGame1() {
	       this.reiniciaJuego();
	    	
	        container.add(new Lemming(this, new Position( 0, 9)));
	        this.numLemmings++;
	        container.add(new Lemming(this, new Position( 3, 2)));
	        this.numLemmings++;
	        container.add(new Lemming(this, new Position( 8, 0)));
	        this.numLemmings++;
	        
	        container.add(new Wall(new Position(1,8)));
	        container.add(new Wall(new Position(1,9)));
	        container.add(new Wall(new Position(4,2)));
	        container.add(new Wall(new Position(4,3)));
	        container.add(new Wall(new Position(4,4)));
	        container.add(new Wall(new Position(5,7)));
	        container.add(new Wall(new Position(8,8)));
	        container.add(new Wall(new Position(6,4)));
	        container.add(new Wall(new Position(6,5)));
	        container.add(new Wall(new Position(6,6)));
	        container.add(new Wall(new Position(6,7)));
	        container.add(new Wall(new Position(9,0)));
	        container.add(new Wall(new Position(9,1)));
	        container.add(new Wall(new Position(9,8)));
	        container.add(new Wall(new Position(9,9)));

	        container.add(new ExitDoor(new Position(5, 4)));
	        
	        container.add(new Lemming(this, new Position( 3, 3)));
	        this.numLemmings++;

	    }
		
		public void initGame2(){
			this.reiniciaJuego();
			container.add(new Lemming(this, new Position( 0, 9)));
			this.numLemmings++;
			container.add(new Lemming(this, new Position( 3, 2)));
			this.numLemmings++;
			        
			container.add(new Lemming(this, new Position( 8, 0)));
			this.numLemmings++;
			       
			       
			        
			container.add(new Wall(new Position(1,8)));
			container.add(new Wall(new Position(1,9)));
			container.add(new Wall(new Position(4,2)));
			container.add(new Wall(new Position(4,3)));
			container.add(new Wall(new Position(4,4)));
			container.add(new Wall(new Position(5,7)));
			container.add(new Wall(new Position(8,8)));
			container.add(new Wall(new Position(6,4)));
			container.add(new Wall(new Position(6,5)));
			container.add(new Wall(new Position(6,6)));
			container.add(new Wall(new Position(6,7)));
			container.add(new Wall(new Position(9,0)));
			container.add(new Wall(new Position(9,1)));
			container.add(new Wall(new Position(9,8)));
			container.add(new Wall(new Position(9,9)));
			       
			        
			container.add(new ExitDoor(new Position(5, 4)));	    	
			       
			container.add(new Lemming(this, new Position( 3, 3)));
			this.numLemmings++;
			container.add(new Wall(new Position(5,3)));
			container.add(new MetalWall(new Position(6,3)));
			container.add(new Lemming(this, new Position( 0, 6)));
			this.numLemmings++;
			container.add(new Lemming(this, new Position( 0, 6)));
			this.numLemmings++;
			this.iniciaRol(new ParachuterRole(),new Position(0, 6));

		}
		
	
	
}
