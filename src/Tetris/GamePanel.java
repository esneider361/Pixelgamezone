package Tetris;
//para mostrar el panel del juego y sus actiualizaciones en segundos

import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import menu.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {//Se crea la clase del panel del juego y se añade la libreria JPanel
	public static final int WIDTH=1000;//tamaño del ancho del panel en WIDTH
	public static final int HEIDTH= 555;//tamaño del alto del panel en HEIDTH
    final int FPS=60;//Esto es para los FPS de actualizacion del panel
    Thread gameThread;//se crea un hilo de ejecucion 
    PlayManager pm;//crea objeto de la clase PlayManager como pm
    JButton reiniciar,exit,pausa;
    public static Sonido musica= new Sonido();//musica inicial objeto
    public static Sonido sonidoefectos= new Sonido();//musica efectos objeto
    
	public GamePanel() {//constructor 
		//configuracion del panel
		this.setPreferredSize(new Dimension(WIDTH,HEIDTH));//se le da le tamaño con dos variables creadas con JDimension
		this.setLayout(null);//ningun diseño prestablecido
		this.setOpaque(false);
		//implementando el teclado
		this.addKeyListener(new TecladoM());//añade la clase TecladoM 
		this.setFocusable(true);//cuando la ventana este en focus recibirá el teclado
		pm= new PlayManager();//inicia el objeto pm
		
		//botones y sus atributos
		pausa=new JButton("");
		pausa.setIcon(new ImageIcon(getClass().getResource("/play_tB.png")));
		pausa.setOpaque(false);
		pausa.setContentAreaFilled(false);
		pausa.setBorderPainted(false);
		pausa.setFocusPainted(false);
		pausa.setBounds(PlayManager.left_x-450,250,300,148);
		this.add(pausa);
		
		reiniciar=new JButton();
		reiniciar.setIcon(new ImageIcon(getClass().getResource("/reset_tB.png")));
		reiniciar.setOpaque(false);
		reiniciar.setContentAreaFilled(false);
		reiniciar.setBorderPainted(false);
		reiniciar.setFocusPainted(false);
		reiniciar.setBounds(PlayManager.left_x-450,400,300,148);
		this.add(reiniciar);
		
		exit=new JButton("");
		exit.setIcon(new ImageIcon(getClass().getResource("/exit_tB.png")));
		exit.setOpaque(false);
		exit.setContentAreaFilled(false);
		exit.setBorderPainted(false);
		exit.setFocusPainted(false);
		exit.setBounds(PlayManager.left_x-450,540,300,148);
		this.add(exit);
		
	}
	public void LaunchGame() {//metodo de lanzador del jugo
		gameThread = new Thread(this);//se asigna el hilo gameThread
		gameThread.start();//inicia el lopp del juego
		musica.play(0,true);
		musica.loop();
	}

	@Override
	public void run() {//metodo run o lanzado
		// loop del juego
		double drawInterval=1000000000/FPS;
		double delta=0;
		long lastTime=System.nanoTime();
		long currentTime;
		while(!gameThread.isInterrupted()) {
			currentTime=System.nanoTime();
			delta +=(currentTime-lastTime)/drawInterval;
			lastTime=currentTime;
			if(delta >=1 ) {
				update();
				repaint();
				delta--;
			}
		  }
		}

	public void update() {
		if(TecladoM.pausa == false && pm.GameOver == false) {//si la tecla pausa esta desactivada
			pm.update();//llama al metodo update del obj pm de la super clase PlayManger//lo que hace este es actualizar la ventana
		}
	}
    @Override
	public void paint(Graphics g) {//metodo con Graphics en componente g
		ImageIcon fondo= new ImageIcon(getClass().getResource("/BackGround_T.png"));
		g.drawImage(fondo.getImage(),0,0,getWidth(),getHeight(),this);
		super.paint(g);//inicia componente g
		Graphics2D g2=(Graphics2D)g;//cambia los grahics2D a graphis y los guarda en g2
		pm.draw(g2);//llama el metodo draw del objeto pm con la componente g2
	}
}