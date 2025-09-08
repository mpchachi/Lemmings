package tp1.logic;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import tp1.execptions.FileConfigException;
import tp1.execptions.GameLoadException;
import tp1.execptions.ObjectParseException;
import tp1.execptions.OffBoardException;
import tp1.view.Messages;

public class FileGameConfiguration implements GameConfiguration{

	private int numCiclo;
	private int numLemmingsBoard;
	private int numLemmingsMuertos;
	private int numLemmingsGanadores;
	private int numLemmingParaGanar;
	private String archivo;
	private GameWorld game;
	private String linea;
	private ArrayList<GameObject> gameObjects = new ArrayList<>();
	public static final GameConfiguration NONE = new FileGameConfiguration();
	
	 public FileGameConfiguration(String fileName, GameWorld game)throws GameLoadException {
		 this.archivo = fileName;
		 this.game = game;
	 }
	 

	 public FileGameConfiguration() {
		super();
	}


	public void loadFileConfiguration()throws FileConfigException{
	        try {
	        BufferedReader br = new BufferedReader(new FileReader(this.archivo));//bufferReader nos permite leer, y FileReader abre el archivo
	            String linea;
	            int cont = 0;
	            while ((linea = br.readLine()) != null) {//Aquí puedes procesar cada línea
                String[] array = linea.split("\\s+");//creamos un array de la línea leída(separa por espacios en blanco)
                this.setLinea(linea);
	                if(cont == 0) {
	                	cont++;
	                	this.numCiclo = Integer.parseInt(array[0]);//Un string que sea un numero(en num) lo devuelve como entero
	                	this.numLemmingsBoard = Integer.parseInt(array[1]);
	                	this.numLemmingsMuertos = Integer.parseInt(array[2]);
	                	this.numLemmingsGanadores = Integer.parseInt(array[3]);
	                	this.numLemmingParaGanar = Integer.parseInt(array[4]);
	                }else {
	                	GameObject obj = GameObjectFactory.parse(linea,this.game);//devuelve los objetos que vamos leyendo
	                	this.gameObjects.add(obj);//los vamos añadiendo a la nueva lista
	                }
	            }
	            br.close();//Cerramos archivo
	            game.guardar(gameObjects);
	        } catch (FileNotFoundException f) {									//antes de la coma lo que queremos quitar, después el nuevo texto
	        	throw new FileConfigException(Messages.FILE_NOT_FOUND.formatted(this.archivo.replace(".txt","")));
	        } catch (IOException e) {											//le quitamos el .txt con el replace
	        	throw new FileConfigException(Messages.READ_ERROR.formatted(this.archivo));
	        }catch(ObjectParseException e) {
	        	throw new FileConfigException(e.getMessage());
        	}catch(IndexOutOfBoundsException n) {
        		throw new FileConfigException(Messages.INVALID_GAME_STATUS.formatted(this.linea));
        	}
			
	 }
	 
	 
	public void setLinea(String linea) {
		this.linea = linea;
	}

	@Override
	public int getCycle() {
		return this.numCiclo;
	}
	@Override
	public int numLemmingsInBoard() {
		return this.numLemmingsBoard;
	}
	@Override
	public int numLemmingsDead() {
		return this.numLemmingsMuertos;
	}
	@Override
	public int numLemmingsExit() {
		return this.numLemmingsGanadores;
	}
	@Override
	public int numLemmingsToWin() {
		return this.numLemmingParaGanar;
	}
	@Override
	public GameObjectContainer getGameObjects() {//Copia profunda
		GameObjectContainer container = new GameObjectContainer();
		for(GameObject obj: gameObjects) {
			container.add(obj.copy());//llamamos al copy de cada objeto
		}
		return container;
	}
	
}