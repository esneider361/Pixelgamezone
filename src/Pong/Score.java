package Pong;

import java.awt.*;


public class Score extends Rectangle{
	
	static int GAME_WIDTH;//posicion de score en ancho
	static int GAME_HEIGTH;//posicion de score en alto
	int jugador1;//varibale para la puntuacion del jugador 1
	int jugador2;//variabñe para la puntúacion del jugador 2
	
	
	Score(int GAME_WIDTH,int GAME_HEIGTH){//constructor
		Score.GAME_WIDTH = GAME_WIDTH;//igualamos las posiciones 
		Score.GAME_HEIGTH= GAME_HEIGTH;
	}
	public void draw(Graphics2D g2) {
		g2.setFont(new Font("04b",Font.PLAIN,60));
		
		g2.setColor(Color.RED);
		g2.fillRoundRect(GAME_WIDTH/2-150,12,298,70,20,20);
		g2.setColor(Color.WHITE);
		g2.drawRoundRect(GAME_WIDTH/2-150,12,298,70,20,20);
		g2.drawLine(GAME_WIDTH/2,0, GAME_WIDTH/2, GAME_HEIGTH-85);
		
		g2.setColor(Color.WHITE);
		g2.drawString(String.valueOf(jugador1/10)+String.valueOf(jugador1%10),(GAME_WIDTH/2)-125,70);
		g2.drawString(String.valueOf(jugador2/10)+String.valueOf(jugador2%10),(GAME_WIDTH/2)+20,70);
		
	}

}
