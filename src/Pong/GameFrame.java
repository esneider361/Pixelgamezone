package Pong;

import java.awt.event.*;
import javax.swing.*;
import menu.*;



public class GameFrame extends JFrame {
	public static Sonido musica= new Sonido();//musica inicial objeto
    public static Sonido sonidoefectos= new Sonido();//musica efectos objeto
	
	GamePanel gp;//crea el objeto de panel
	public GameFrame(){//constructor
	   gp= new GamePanel();//crea la instacia del panel
	   this.add(gp);//añadiendo el panel a la ventana 
	   this.setTitle("Ping - Pong");//nombre de la ventana 
	   this.setResizable(true);//si sera pude reajustar la pantalla o no
	   this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//si se cierra la ventana se cierra el programa
	   this.setExtendedState(MAXIMIZED_BOTH);
	   this.setLocationRelativeTo(null);//para que la pantalla salga en la mitad de la pantalla
	   this.setVisible(true);//para que se vea la
	   musica.play(8,true);
	   musica.loop();
	   
	   gp.reiniciar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				gp.gameThread.interrupt();
				gp.pm.newPaletas();//llamamos al metodo para crear las paletas 
				gp.pm.newBola();//el metodo para crear la bola 
				gp.pm.score = new Score(GamePanel.GAME_WIDTH,GamePanel.GAME_HEIGHT);//inicializamos el objeto de la clase score con dos variables como parametros
				musica.stop();
				new GameFrame();
				dispose();
			}
			});
		gp.devolver.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				gp.gameThread.interrupt();
				musica.stop(); //fin 
				new MenuPrincipalF();
				dispose();
			}
			});
		gp.pausar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(gp.pause) {
					gp.pausar.setIcon(new ImageIcon(getClass().getResource("/stop_pB.png")));
					musica.play(8,true);
					gp.pause=false;
					gp.pausar.setEnabled(false);
					gp.pausar.setEnabled(true);
				}
				else {
					musica.stop();
					gp.pausar.setIcon(new ImageIcon(getClass().getResource("/play_pB.png")));
					gp.pause=true;
				}
			}
			});
	   }
}