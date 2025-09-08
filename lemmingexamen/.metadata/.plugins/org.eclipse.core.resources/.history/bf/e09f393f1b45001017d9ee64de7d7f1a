package tp1.logic;

import tp1.execptions.GameLoadException;
import tp1.execptions.OffBoardException;
import tp1.view.GameView;

public interface GameModel {
	
	public void update();
	//public void initGame0();
	//public void initGame1();
	public int getNivelJuego();
	public String help();
	public int numLemmingsInBoard();
	public boolean isFinished();
	public void exit();
	public LemmingRole getRole(LemmingRole role);
	public boolean rol(LemmingRole role,Position pos) throws OffBoardException;
	public boolean resetear(int level);
	public void carga(String archivo,GameView view) throws GameLoadException;
	
}
