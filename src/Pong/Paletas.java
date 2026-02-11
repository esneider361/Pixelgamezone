package Pong;

import java.awt.*;
import java.awt.event.*;


public class Paletas extends Rectangle implements KeyListener{
	int id;//identificador de jugador ID (1)primer jugador (2)segiundo jugador
	int velY;//velocidad de las paletas en el eje Y
	int speed = 10;
	
	
	Paletas(int x, int y,int paleta_width,int paleta_height,int id){//constructor con parametros a recibir 
		super(x,y,paleta_width,paleta_height);//agragamos los parametros a la superclase 
		this.id= id;//asiganos la id del parametro a la id del contructor 
	}
	public void keyPressed(KeyEvent e) {//eventos para las paletas cuando esta la tecla presionada 
		switch(id){//dependiendo la id para saber que jugador es
		case 1://paleta 1 o priemr jugador 
			if(e.getKeyCode()==KeyEvent.VK_W) {//si el codigo obtenido por la comp e es igual al codigo de la tecla W
				setYDirection(-speed);//sube speedpx la posicion en Y en el metodo setYD..
				move();//llama al metodo move
			}
			if(e.getKeyCode()==KeyEvent.VK_S) {//si el codigo obtenido por la comp e es igual al codigo de la tecla S
				setYDirection(speed);//baja speedpx la posicion en Y en el metodo setYD..
				move();//llama al metodo move
			}
			break;
		case 2://paleta 2 o segundo jugador
			if(e.getKeyCode()==KeyEvent.VK_UP) {//si el codigo obtenido por la comp e es igual al codigo de la tecla arriba
				setYDirection(-speed);//sube speedpx la posicion en Y en el metodo setYD..
				move();//llama al metodo move
			}
			if(e.getKeyCode()==KeyEvent.VK_DOWN) {//si el codigo obtenido por la comp e es igual al codigo de la tecla abajo
				setYDirection(speed);//baja speedpx la posicion en Y en el metodo setYD..
				move();//llama al metodo move
			}
			break;
		}
	}
	public void keyReleased(KeyEvent e) {//eventos para las paletas cuando esta la tecla liberada 
		switch(id){//dependiendo la id para saber que jugador es
		case 1://paleta 1 o primer jugador 
			if(e.getKeyCode()==KeyEvent.VK_W) {//si el codigo obtenido por la comp e es igual al codigo de la tecla W
				setYDirection(0);//para la paleta
				move();//llama al metodo move
			}
			if(e.getKeyCode()==KeyEvent.VK_S) {//si el codigo obtenido por la comp e es igual al codigo de la tecla S
				setYDirection(0);//para la paleta
				move();//llama al metodo move
			}
			break;
		case 2://paleta 2 o segundo jugador
			if(e.getKeyCode()==KeyEvent.VK_UP) {//si el codigo obtenido por la comp e es igual al codigo de la tecla arriba
				setYDirection(0);//para la paleta
				move();//llama al metodo move
			}
			if(e.getKeyCode()==KeyEvent.VK_DOWN) {//si el codigo obtenido por la comp e es igual al codigo de la tecla abajo
				setYDirection(0);//para la paleta
				move();//llama al metodo move
			}
			break;
		}
	}
	public void setYDirection(int YDirection) {//las paletas solo se moveran en el eje Y
		velY = YDirection;//se guarda la y direction en la velY
	}
	public void move() {//movimineto
		y= y+ velY;// la posicion y se le suma la posicion de velY
	}
	public void draw(Graphics2D g2) {//dibujo de la paleta 
		if(id==1) {//si la id es 1 de primer jugador
			g2.setColor(Color.RED);
		}
		else{//si no sera segundo jugador
			g2.setColor(Color.BLUE);
		}
		g2.fillRect(x,y,width,height);
	}
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
}
