package tp1.logic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import tp1.execptions.ObjectParseException;
import tp1.execptions.OffBoardException;
import tp1.execptions.RoleParseException;
import tp1.logic.gameobjects.ExitDoor;
import tp1.logic.gameobjects.Lemming;
import tp1.logic.gameobjects.MetalWall;
import tp1.logic.gameobjects.Wall;
import tp1.logic.lemmingRoles.DownCaverRole;
import tp1.logic.lemmingRoles.ParachuterRole;
import tp1.logic.lemmingRoles.WalkerRole;
import tp1.view.Messages;

public class GameObjectFactory {

	private static List<GameObject> AVAILABLE_OBJECTS = Arrays.asList(new Lemming(), 
			new Wall(), new ExitDoor(), new MetalWall());
	
	
	public static GameObject parse(String line, GameWorld game) throws ObjectParseException{
		 String[] words = line.trim().split("\\s+");
		 GameObject obj;
		 int fila = 0, col = 0;
			for(GameObject g: AVAILABLE_OBJECTS) {
				if(g.matchName(words[1])) {
					String[] array = words[0].split("");
					//la pos 0 es el parentesis
					//la pos 2 es la coma
				try {
					if(array.length == 6) {
	                    if(array[2].equals(",")) {//si la pos 2 del array es una coma significa que el num >= 10 está en la col
	                        String arrayPos = array[3] + array[4];
	                         col = Integer.parseInt(arrayPos);
	                    }else {//Está en la fila
	                        String arrayPos = array[1] + array[2];
	                         fila = Integer.parseInt(arrayPos);
	                    }
	                }else if(array.length == 7){//tanto la fila como la col son >= 10
	                    String arrayPos = array[4] + array[5];
	                     col = Integer.parseInt(arrayPos);
	                    String arrayPos1 = array[1] + array[2];
	                     fila = Integer.parseInt(arrayPos1);
	                }else {//ni fila ni col es >= 10
	                     fila = Integer.parseInt(array[1]);
	                     col = Integer.parseInt(array[3]);
	                }
				}catch(NumberFormatException f) {
					throw new ObjectParseException(Messages.INVALID_OBJECT_POSITION.formatted(line));
				}
				     Position pos = new Position(fila,col);
				     if(!pos.isInBoard()) {
				    	 throw new ObjectParseException(Messages.OBJECT_POSITION_OUT_BOARD.formatted(line));
				     }
				     if(words.length > 2) {//Sabemos que entonces es un Lemming
						 LemmingRole role = comparaRol(words[4]);
						 if(role == null) {
							 throw new ObjectParseException(Messages.INVALID_LEMMING_ROLE.formatted(line));
						 }
	                   Direction dir = stringDir(words[2]);
	                   if(dir == null) {
	                	   throw new ObjectParseException(Messages.UNKNOWN_GAME_OBJECT_DIRECTION.formatted(line));
	                   }
	                    int pasos = Integer.parseInt(words[3]);
	                    if(pasos > 2) {
	                    	throw new ObjectParseException(Messages.INVALID_LEMMING_DIRECTION.formatted(line));
	                    }
	                     obj = g.creaObjecto(pos, dir, role, pasos,game);
	                }else {//No es lemming
	                	 obj = g.creaObjecto(pos,null,null,0,game);
	                }
					return obj;
				}
			}
		throw new ObjectParseException(Messages.UNKNOWN_GAME_OBJECT.formatted(line));
	}
	
	
	
	private static LemmingRole comparaRol(String rol) {
        LemmingRole role = null;
        if(rol.equals("Walker")) {
            role = new WalkerRole();
        }
        return role;
    }
    private static Direction stringDir(String direccion) {
        Direction dir= null;
        if(direccion.equals("RIGHT")) {
            dir = Direction.RIGHT;
        }else if(direccion.equals("LEFT")) {
        	dir = Direction.LEFT;
        }else if(direccion.equals("DOWN")) {
        	dir = Direction.DOWN;
        }else if(direccion.equals("UP")) {
        	dir = Direction.UP;
        }
        return dir;
    }
    
    public int cambiar(String n) {
		String variableEnt = n;
		Character x = variableEnt.charAt(0);
		int fila = Character.toUpperCase(x);
		return Character.toLowerCase(fila)- 'a';
	}	
    	
	
	
}
