package Tetris;

import java.awt.event.*;



public class TecladoM extends tbloque implements KeyListener{//la clase TecladoM implementa los metodos de KeyListener
	public static boolean spacepress,abapress,izpress,derpress, pausa,reiniciar;//variables para saber que si se preciono en el teclado para mover tbloques
	tbloque tb= new tbloque();
	public void keyTyped(KeyEvent e) {
		
	}
	public void keyPressed(KeyEvent e) {//cuando se preciona algo en el teclado
		int code= e.getKeyCode();//recibe la id de la tecla que se preciono y lo guarda en code
		if (code == KeyEvent.VK_SPACE) {//si la ID tecla que se preciono es la misma que la Id de la tecla up
			spacepress= true;//la varible entra en verdadera
		}
		if (code == KeyEvent.VK_DOWN) {//si la ID de la tecla que se preciono es la misma que la Id de la tecla down
			abapress= true;//la varible entra en verdadera
		}
		if(tb.izColision = true) {
			if (code == KeyEvent.VK_LEFT) {//si la ID de la tecla que se preciono es la misma que la Id de la tecla left
				izpress= true;//la varible entra en verdadera
			}	
		}
		if(tb.derColision = true) {
		    if (code == KeyEvent.VK_RIGHT) {//si la ID de la tecla que se preciono es la misma que la Id de la tecla rights	
			   derpress= true;//la varible entra en verdadera
		    }
		}
		if (code == KeyEvent.VK_ESCAPE) {
			if(pausa) {
				pausa= false;//la varible entra en falsa
				GamePanel.musica.play(0, true);
				GamePanel.musica.loop();
			}
			else {
				pausa= true;//la variable entra en verdadera
				GamePanel.musica.stop();
			}
		}

	}
	public void keyReleased(KeyEvent e) {
		
	}
}
