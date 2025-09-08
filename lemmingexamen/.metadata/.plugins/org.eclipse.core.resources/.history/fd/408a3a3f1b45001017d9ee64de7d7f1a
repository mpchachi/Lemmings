package tp1.logic;

import java.util.ArrayList;
import tp1.view.Messages;

public class GameObjectContainer {

	private ArrayList<GameObject> gameObjects;
	
	public GameObjectContainer() {
        gameObjects = new ArrayList<>();
    }
	
	public GameObjectContainer(ArrayList<GameObject> lista) {
		gameObjects= lista;
	}
    public void add(GameObject object) { 
        gameObjects.add(object); 
    }
    public void remove(GameObject object) {
    	gameObjects.remove(object);
    }
   
	public String pintaTablero(Position pos) {
        String respuesta = Messages.EMPTY;
        for(int i = 0;i < this.gameObjects.size(); i++) {
            if(this.gameObjects.get(i).isInPosition(pos)) {
                respuesta += this.gameObjects.get(i).getIcon();
            }
        }
        return respuesta;
    }
	
	 public void update() {
	        for (int i = 0; i < gameObjects.size(); i++) {
	            GameObject object = gameObjects.get(i);
	            object.update();
	        }
	        removeMuertos();//se elimnen los objetos muertos
	 }
	 
	 public boolean role(LemmingRole role, Position pos) {
		 int n = 0; 
		 boolean set = false;
		 boolean existe = false;
		 int cont = 0;
			for(int i = 0; i < gameObjects.size(); i++) {	
				boolean w = this.gameObjects.get(i).compararRole(role);
				if(this.gameObjects.get(i).isInPosition(pos) && !w && cont < 1) {
					n = i;
					cont++;
					existe = true;
				}
			}
			if(existe) {
				 set = gameObjects.get(n).setRole(role);
				this.update();
			}
			return set;
		}
	 
	 public void initRole(LemmingRole role, Position pos) {
		 int i = 0;
		 int n = 0;
		 boolean init = false;
		 int cont = 0;
		 while(i < this.gameObjects.size() && !init) {
			 if(this.gameObjects.get(i).isInPosition(pos)) {
				 cont++;
				 if(cont > 1) {
					 init = true;
					 n= i;
				 }
			}
			 i++;
		 }
		 if(init) {
			 gameObjects.get(n).setRole(role);
		 }
	 }
	 
	 
	 public void borrarP(Position pos) {
		 int n = 0; 
	        boolean existePared = false;
	           for(int i = 0; i < gameObjects.size(); i++) {
	               if(this.gameObjects.get(i).isInPosition(pos)) {
	                   n = i;
	                   existePared = true;
	               }
	           }
	           if(existePared) {
	        	   gameObjects.get(n).setAlive(false);
	           }
	 }
	 
	 
	 private void removeMuertos() {
		GameObject objeto;
		int i = gameObjects.size() - 1;
			while (i >= 0) {
				objeto = gameObjects.get(i);
				if (!objeto.isAlive()) 
					gameObjects.remove(i);
				i--;
			}
	}

	 public boolean Solid(Position pos) {
		boolean es = false;
		for(int i = 0; i < this.gameObjects.size(); i++) {
			if(gameObjects.get(i).isInPosition(pos) && gameObjects.get(i).isSolid()) {
				es = true;
			}
		}
		return es;	 
	}
	 
	 public boolean receiveInteractionsFrom(GameItem obj) {
		 boolean hay = false;
		 for(int i = 0; i < this.gameObjects.size(); i++) {
			 if(this.gameObjects.get(i).receiveInteraction(obj)) {
				 hay = true;
			 }
		 }
		return hay;
	 }
	 
	public boolean comprobrar(Position pos, LemmingRole role) {
		boolean hay = false;
		for(int i = 0; i < gameObjects.size(); i++) {
			if(this.gameObjects.get(i).isInPosition(pos)) {
				if(this.gameObjects.get(i).compararRole(role)) {
					hay = true;
				}
			}
		}
		return hay;
	}

	public void guarda(ArrayList<GameObject> lista) {
		
		for(int i = 0; i < this.gameObjects.size(); i++) {//Antigua lista
			this.gameObjects.get(i).setAlive(false);
		}
		this.removeMuertos();//eliminamos todos los objetos de la lista antigua
		
		for(int i = 0; i < lista.size(); i++) {
			this.gameObjects.add(lista.get(i));//guardamos todos los objetos en la nueva
		}
	}
	
	
	
	 
}
