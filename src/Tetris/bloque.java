package Tetris;
//esta creara un bloque 
import java.awt.*;

public class bloque extends Rectangle {//clase principal con una extencion de Rectangle
	
	public int x,y;//variables globales
	public static final int SIZE=30;//30x30 bloques
	public Color c;//variable tipo Color guardada en c
	
	public bloque(Color c) {//metodo constructor con la informacion del color
		this.c = c;//guarda la variable global c en local c
	}
	public void draw(Graphics2D g2) {//metodo dibujo
		int margen = 2;//margen para los bloques
		g2.setColor(c);//aplica el color a c
		g2.fillRect(x,y,SIZE-(margen*2),SIZE-(margen*2));//se crea el bloque y se le resta la margen
	}

}
