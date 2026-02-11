package Tetris;

import java.awt.Color;

public class bloque_Z2 extends tbloque {
	public bloque_Z2() {
		create(Color.PINK);
	}
	public void setXY(int x, int y) {
		// o o 
		//   o o
		//creacion del tetrabloque y las posiciones de cada bloque
		b[0].x= x;
		b[0].y= y;
		b[1].x=b[0].x+bloque.SIZE; 
		b[1].y= b[0].y;
		b[2].x= b[0].x;
		b[2].y= b[0].y-bloque.SIZE;
		b[3].x= b[0].x-bloque.SIZE;
		b[3].y= b[0].y-bloque.SIZE;
	}
	public void direccion1() {
		// o o 
		//   o o 
		//
		//rotacion del tetrabloque y las posiciones de cada bloque
		tempB[0].x= b[0].x;
		tempB[0].y= b[0].y;
		tempB[1].x=b[0].x+bloque.SIZE; 
		tempB[1].y= b[0].y;
		tempB[2].x= b[0].x;
		tempB[2].y= b[0].y-bloque.SIZE;
		tempB[3].x= b[0].x-bloque.SIZE;
		tempB[3].y= b[0].y-bloque.SIZE;
				
		updateXY(1);
	}
	public void direccion2() {
	    //     o
		//   o o
		//   o 
		//rotacion del tetrabloque y las posiciones de cada bloque
		tempB[0].x= b[0].x;
		tempB[0].y= b[0].y;
		tempB[1].x=b[0].x; 
		tempB[1].y= b[0].y+bloque.SIZE;
		tempB[2].x= b[0].x+bloque.SIZE;
		tempB[2].y= b[0].y;
		tempB[3].x= b[0].x+bloque.SIZE;
		tempB[3].y= b[0].y-bloque.SIZE;
					
		updateXY(2);
	}
	public void direccion3() {
	    //   
		// o o 
		//   o o
		//rotacion del tetrabloque y las posiciones de cada bloque
		tempB[0].x= b[0].x;
		tempB[0].y= b[0].y;
		tempB[1].x=b[0].x-bloque.SIZE; 
		tempB[1].y= b[0].y;
		tempB[2].x= b[0].x;
		tempB[2].y=b[0].y+bloque.SIZE;
		tempB[3].x= b[0].x+bloque.SIZE;
		tempB[3].y= b[0].y+bloque.SIZE;
						
		updateXY(3);
	}
    public void direccion4() {    
	    //   o
		// o o 
		// o  
		//rotacion del tetrabloque y las posiciones de cada bloque
		tempB[0].x= b[0].x;
		tempB[0].y= b[0].y;
		tempB[1].x=b[0].x; 
		tempB[1].y= b[0].y-bloque.SIZE;
		tempB[2].x= b[0].x-bloque.SIZE;
		tempB[2].y=b[0].y;
		tempB[3].x= b[0].x-bloque.SIZE;
		tempB[3].y= b[0].y+bloque.SIZE;
						
		updateXY(4);
	}
}

