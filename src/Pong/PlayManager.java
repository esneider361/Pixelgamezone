package Pong;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.util.Random;

public class PlayManager {
	//se le da un tamaño de la zona y todos la zonas de los paneles 
		static final int GAME_WIDTH = 1366;//ancho
		static final int GAME_HEIGHT =700;//largo, se simula el ancho de la mesa y se entero int 
		
		//tamaño pelotas y paletas
		static final int Bola_Diam = 20;//diametro de la pelota sera de 20pixeles
		static final int Paleta_width = 25;//ancho en pixeles 
		static final int Paleta_height = 100;//largo en pixeles
		int limitescore = 7;
		Image image;//creamos obj tipo img
		Graphics graphics;//creamos obj tipo graphics 
		Random random;//creamos obj tipo ramdom
		Paletas paleta1;//creamos obj tipo paleta 
		Paletas paleta2;//creamos obj tipo paleta
		Bola bola;
		Score score;

		public PlayManager(){//constructor
			newPaletas();//llamamos al metodo para crear las paletas 
			newBola();//el metodo para crear la bola 
			score = new Score(GAME_WIDTH,GAME_HEIGHT);//inicializamos el objeto de la clase score con dos variables como parametrosn
		}
		public void newBola() {//llamar nuevas bolas
			random = new Random();//iniciamos el obj 
			bola = new Bola((GAME_WIDTH/2)-(Bola_Diam/2),random.nextInt(GAME_HEIGHT-Bola_Diam),Bola_Diam,Bola_Diam);//iniciamos el obj bola con unos parametros para su posicion y t
		}
		public void newPaletas() {//llamar las paletas
			//inicializamos los obj de Paletas
			paleta1= new Paletas(0,(GAME_HEIGHT/2)-(Paleta_height/2),Paleta_width,Paleta_height,1);
			paleta2= new Paletas(GAME_WIDTH-Paleta_width,(GAME_HEIGHT/2)-(Paleta_height/2),Paleta_width,Paleta_height,2);	
		}
		public void draw(Graphics2D g2) {//dibujar graficos 
			//se le pasa al metodo draw de la paleta el comp g y se dibuja
			paleta1.draw(g2);
			paleta2.draw(g2);
			bola.draw(g2);
			score.draw(g2);
			
			if(score.jugador1>=limitescore) {
	    		g2.setColor(Color.RED);
	    		g2.fillRoundRect(GAME_WIDTH/2-183,GAME_HEIGHT-225,366,120,40,40);
	    		g2.setStroke(new BasicStroke(7f));//ancho del trazos
	    		g2.setColor(Color.WHITE);
	    		g2.drawRoundRect(GAME_WIDTH/2-183,GAME_HEIGHT-225,366,120,40,40);
				g2.setFont(new Font("04b", Font.PLAIN, 35));//configuracion de el tipo de letra, plano, tamaño
				g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);//suavizado en el texto
				g2.drawString("JUGADOR 1",GAME_WIDTH/2-145,GAME_HEIGHT-175);//texto y posición de este
				g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);//suavizado en el texto
				g2.drawString("!WINS!",GAME_WIDTH/2-80,GAME_HEIGHT-120);//texto y posición de este
		     }
		     else if(score.jugador2>=limitescore){
		    	 g2.setColor(Color.RED);
		         g2.fillRoundRect(GAME_WIDTH/2-183,GAME_HEIGHT-225,366,120,40,40);
		    	 g2.setStroke(new BasicStroke(7f));//ancho del trazos
		    	 g2.setColor(Color.WHITE);
		    	 g2.drawRoundRect(GAME_WIDTH/2-183,GAME_HEIGHT-225,366,120,40,40);
				 g2.setFont(new Font("04b", Font.PLAIN, 35));//configuracion de el tipo de letra, plano, tamaño
				 g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);//suavizado en el texto
				 g2.drawString("JUGADOR 2",GAME_WIDTH/2-145,GAME_HEIGHT-175);//texto y posición de este
			 	 g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);//suavizado en el texto
				 g2.drawString("!WINS!",GAME_WIDTH/2-80,GAME_HEIGHT-120);//texto y posición de este
		     }
		}
		public void move() {//mover 
			paleta1.move();
			paleta2.move();
			bola.move();
		}
		public void colision() {//verificar colision
			
			//parar la bola en los laterales superor e inferior del marco y con las paletas
			if(bola.y<=0) {//si la paleta en y es igual al punto de origen de y
				bola.setYDirection(-bola.velY);//iguala la direccion de la pelota a su direccion inversa 
			}
			if(bola.y>=GAME_HEIGHT-Bola_Diam) {//si la pelota es igual a el ancho del panel menos el diametro de la pelota
				bola.setYDirection(-bola.velY);//iguala la direccion de la pelota a su direccion inversa
			}
			//parar la pelota cuando choca con las paletas
			if(bola.intersects(paleta1)) {//se llama al metodo intersects de Rectangle para comparar los objetos
				bola.velX = Math.abs(bola.velX);
				//opcional, para aumentar la velocidad en la vola cada que se choca con la paleta1
				bola.velX++;
				if(bola.velY>0) {
					bola.velY++;
				}
				else{
				 bola.velY--;
			    }
				bola.setXDirection(bola.velX);
				bola.setYDirection(bola.velY);
			}
			if(bola.intersects(paleta2)) {//se llama al metodo intersects de Rectangle para comparar los objetos
				bola.velX = Math.abs(bola.velX);
				//opcional, para aumentar la velocidad en la vola cada que se choca con la paleta2
				bola.velX++;
				if(bola.velY>0) {
					bola.velY++;
				}
				else{
				 bola.velY--;
			    }
				bola.setXDirection(-bola.velX);
				bola.setYDirection(-bola.velY);
			}
			
			//parar paletas en los laterales superio e inferior del frame o marco
			if(paleta1.y<=0) {//si la paleta en y es igual al punto de origen de y
				paleta1.y=0;//iguala la posicion de la paleta en y a 0 o origen
			}
			if(paleta1.y>=GAME_HEIGHT-Paleta_height) {//si la paleta es igual a el ancho del panel menos el ancho de la paleta
				paleta1.y=GAME_HEIGHT-Paleta_height;//iguala la posicion a el ancho del panel menos el ancho de la paleta
			}
			if(paleta2.y<=0) {//si la paleta en y es igual al punto de origen de y
				paleta2.y=0;//iguala la posicion de la paleta en y a 0 o origen
			}
			if(paleta2.y>=GAME_HEIGHT-Paleta_height) {//si la paleta es igual a el ancho del panel menos el ancho de la paleta
				paleta2.y=GAME_HEIGHT-Paleta_height;//iguala la posicion a el ancho del panel menos el ancho de la paleta
			}
			//dar 1 punto al jugador 1 y crear nuevos paletas y bola
			if(bola.x<=0) {
				score.jugador2++;
				newPaletas(); 
				newBola();
			}
			if(bola.x>=GAME_WIDTH-Bola_Diam) {
				score.jugador1++;
				newPaletas(); 
				newBola();
			}
		}
}
