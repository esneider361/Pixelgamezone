package Pong;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;



public class GamePanel extends JPanel implements Runnable{
	
	//se le da un tamaño de la zona y todos la zonas de los paneles 
	static final int GAME_WIDTH = 1366;//ancho
	static final int GAME_HEIGHT =700;//largo, se simula el ancho de la mesa y se entero int 
	static final Dimension Tamaño_Pantalla = new Dimension(GAME_WIDTH,GAME_HEIGHT);//tamaño de todos los paneles
	PlayManager pm;
	Thread gameThread;//creamos obj tipo hilo
	JButton reiniciar,devolver,pausar,play;
	public boolean pause;

	public GamePanel(){//constructor
		pm= new PlayManager();
		this.setFocusable(true);//para que reciba le teclado cuando la ventana o panel este en focus
		this.addKeyListener(new AL());//añadimos al panel a la lista de eventos keylistener con la clase interna AL
		this.setOpaque(false);
		this.setLayout(null);//ningun diseño prestablecido
		gameThread = new Thread(this);//inicializamos el hilo y se implementa a la interfaz ejecutable this con Runabble
	    gameThread.start();//arrancamos el hilo
	  //atributos de boton
		devolver=new JButton();
		devolver.setIcon(new ImageIcon(getClass().getResource("/back_pB.png")));
		devolver.setOpaque(false);
		devolver.setContentAreaFilled(false);
		devolver.setBorderPainted(false);
		devolver.setBounds(500,580,130,130);
		this.add(devolver);
		
		reiniciar=new JButton();
		reiniciar.setIcon(new ImageIcon(getClass().getResource("/reset_pB.png")));
		reiniciar.setOpaque(false);
		reiniciar.setContentAreaFilled(false);
		reiniciar.setBorderPainted(false);
		reiniciar.setBounds(618,580,130,130);
		this.add(reiniciar);
		
		pausar=new JButton();
		pausar.setIcon(new ImageIcon(getClass().getResource("/stop_pB.png")));
		pausar.setOpaque(false);
		pausar.setContentAreaFilled(false);
		pausar.setBorderPainted(false);
		pausar.setBounds(736,580,130,130);
		this.add(pausar);
	}
	
	public void paint(Graphics g) {//crear graficos
		
		//crear fondo con imagen
		ImageIcon fondo= new ImageIcon(getClass().getResource("/BackGround_P.jpg"));
		g.drawImage(fondo.getImage(),0,0,getWidth(),getHeight(),this);
	   
		//llamada a los paint de las otras clases
 		super.paint(g);
 		Graphics2D g2=(Graphics2D)g;//cambia los grahics2D a graphis y los guarda en g2
		pm.draw(g2);//llama el metodo draw del objeto pm con la componente g2
	}
	public void run() {//loop del juego para fps en hilos y subprocesos 
		long lastTime = System.nanoTime();//variable long que almacena nanotiempo del sistema 
		double amountofTicks = 60.0;//numero de repeticiones o ticks
		double ns= 1000000000/ amountofTicks;//tiempo en milisegundos en ns double
		double Delta= 0;//para guaradar nanoseg nuevo
		long CurrentTime;
		while(!gameThread.isInterrupted()) {//mientras que run sea verdadero
			CurrentTime= System.nanoTime();//se crea una nueva variable para gurdar un nanoseg
			Delta += (CurrentTime - lastTime)/ns;//se le suma a delta la resta del nuevo nanoseg el viejo nanoseg
			lastTime = CurrentTime;//se iguala el nanoseg anterior al nuevo nanoseg
			if(Delta >=1) {//si delta es mayor a 1 sera por que se sumo y guardo antes 
				update();
				repaint();//pintara los componentes
				Delta--;//reiniciara el delta 
			}
		}
	}
	
	public void update() {
		if(pm.score.jugador1>=pm.limitescore ||pm.score.jugador2>=pm.limitescore) {
			GameFrame.sonidoefectos.play(7,true);
			gameThread.interrupt();
		}
		if(pause == false && pm.score.jugador1<pm.limitescore || pm.score.jugador2<pm.limitescore) {
			pm.move();//se moveran los componentes 
			pm.colision();//chequeara la colision 
		}
	}
	public class AL implements KeyListener{//nueva clase para llamar las acciones del teclado
		
		public void keyPressed(KeyEvent e) {//cuando tecla presionada
			if(pm.score.jugador1<pm.limitescore && pm.score.jugador2<pm.limitescore) {//si el limite del jugador uno o dos no allegado atres
				pm.paleta1.keyPressed(e);
				pm.paleta2.keyPressed(e);
			}
		}
		@Override
		public void keyReleased(KeyEvent e) {//tecla liberada
			if(pm.score.jugador1<pm.limitescore && pm.score.jugador2<pm.limitescore) {
				pm.paleta1.keyReleased(e);
				pm.paleta2.keyReleased(e);
			}
		}
		@Override
		public void keyTyped(KeyEvent e) {
			// TODO Auto-generated method stub
			
		}
	}
 }
