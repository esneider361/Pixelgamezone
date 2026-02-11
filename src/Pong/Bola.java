package Pong;

import java.awt.*;
import java.util.*;


public class Bola extends Rectangle {
	
	Random random;//
	double velX;//velocidad de la bola en x 
	double velY;//velicidad de la 	bola en y
	double Ispeed=2.5;
	
	Bola(int x,int y, int width, int height){//constructor
		super(x,y,width,height);//le asigna los valores de las variables locales a la superclase
		random = new Random();//inicia obj random
		int randomxD = random.nextInt(2);// dos numeros 0 o 1, 0 para izq y 1 para der
		int randomyD = random.nextInt(2);//dos numero 0 o 1,0 para arr y 1 para aba
		if(randomxD == 0) {//si randomxD iguala 0
			randomxD--;//resta a randomxD
		}
		setXDirection(randomxD*Ispeed);//agrega le numero a el metodo setxDirection
		if (randomyD == 0) {//si randomyD igual a 0
			randomyD--;//resta randomyD
		}
		setYDirection(randomyD*Ispeed);//agrega el numero a el metodo setyDirection
	}
	public void setXDirection(double randomXDirection) {//crea una variable int que sera ramdon en el eje x para la bola
		velX= randomXDirection;//guarda el numero
	}
    public void setYDirection(double randomYDirection) {//crea una variable int que sera ramdon en el eje y para la bola
    	velY= randomYDirection;//guarda el numero
	}
    public void move() {//movimiento de la bola 
    	x += velX;//suma, cada que se mueve, el numero a su posicion en x 
    	y += velY;//suma, cada que se mueve, el numero a su posicion en y
    }
    public void draw(Graphics2D g2) {//dibujo de la bola 
    	g2.setColor(Color.YELLOW);//color de la bola 
    	g2.fillOval(x,y,width,height);//posicion y tamaño
    }
	
}
