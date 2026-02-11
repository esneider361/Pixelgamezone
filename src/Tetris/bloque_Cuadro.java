package Tetris;

import java.awt.Color;

public class bloque_Cuadro extends tbloque{
	public bloque_Cuadro(){
		create(Color.MAGENTA);
	}
	public void setXY(int x, int y) {
		// o o
		// o o
		//creacion del tetrabloque y las posiciones de cada bloque
		b[0].x= x;
		b[0].y= y;
		b[1].x=b[0].x-bloque.SIZE; 
		b[1].y= b[0].y;
		b[2].x= b[0].x;
		b[2].y= b[0].y-bloque.SIZE;
		b[3].x= b[0].x-bloque.SIZE;
		b[3].y= b[0].y-bloque.SIZE;
	}
	public void direccion1() {}
	public void direccion2() {}
	public void direccion3() {}
	public void direccion4() {}
}

