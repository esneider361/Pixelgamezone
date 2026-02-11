package Sneake;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;


public class Contenedor extends JPanel {
	
	JButton exit,reiniciar,pausa;
	public Contenedor(){
		
		this.setOpaque(false);
		this.setFocusable(false); //que el panel del juego reciba el foco, captura eventos del teclado
		
	    pausa = new JButton();
	    reiniciar = new JButton();
	    exit = new JButton();
	    
	    exit.setIcon(new ImageIcon(getClass().getResource("/exit_tB.png")));
	    exit.setOpaque(false);
	    exit.setContentAreaFilled(false);
	    exit.setBorderPainted(false);
	    exit.setFocusable(false);
        this.add(exit);
        
        reiniciar.setIcon(new ImageIcon(getClass().getResource("/reset_tB.png")));
        reiniciar.setOpaque(false);
        reiniciar.setContentAreaFilled(false);
        reiniciar.setBorderPainted(false);
        reiniciar.setFocusable(false);
        this.add(reiniciar);
        
        pausa.setIcon(new ImageIcon(getClass().getResource("/play_tB.png")));
        pausa.setOpaque(false);
        pausa.setContentAreaFilled(false);
        pausa.setBorderPainted(false);
        pausa.setFocusable(false);
        this.add(pausa);
   }
	
	 public void paintComponent(Graphics g) { //se llama autom si es necesario pintar el panel de juego
		ImageIcon fondo= new ImageIcon(getClass().getResource("/sne.jpg"));
		g.drawImage(fondo.getImage(),0,0,getWidth(),getHeight(),this);
		super.paintComponent(g);
		Graphics2D g2=(Graphics2D)g;//cambia los grahics2D a graphis y los guarda en g2
		paint(g2);//llama el metodo draw del objeto pm con la componente g2
	 }
	 public void paint(Graphics2D g2) { //se llama autom si es necesario pintar el panel de juego
		 g2.setStroke(new BasicStroke(10f));
		 g2.setColor(Color.YELLOW);
		 g2.drawRect((this.getWidth()/2)-305,(this.getHeight()/2)-305,610,610);
     }
}
