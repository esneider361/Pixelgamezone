package Tetris;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import menu.MenuPrincipalF;


public class GameWindow extends JFrame {
	GamePanel gp;
	public GameWindow() {
	//añadiendo le panel a el marco
	gp = new GamePanel();//se crea objeto gp de la clase Panel
	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//AL CERRAR CON EL BOTON DE LA VENTANA SE CIERRA EL PROGRAMA
	this.setLocationRelativeTo(null);//aparesca en mitad de pantalla ya que especificamos la pantalla
	this.setExtendedState(MAXIMIZED_BOTH);
    this.add(gp);//se añade a el marco o venta el objeto de Panel
	this.setVisible(true);//para que se vea en la pantalla
	
	gp.LaunchGame();//se llama al metodo launch del gp para iniciar el juego
	gp.reiniciar.addActionListener(new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
			gp.gameThread.interrupt();
			PlayManager.StaticBloques.clear();
			GamePanel.musica.stop();
			PlayManager.interCaida = 60;
			new GameWindow();
			dispose();
		}
		});
	gp.exit.addActionListener(new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
			gp.gameThread.interrupt();
			GamePanel.musica.stop();
			new MenuPrincipalF();
			dispose();
		}
		});
	gp.pausa.addActionListener(new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
				if(TecladoM.pausa==true) {
					gp.pausa.setIcon(new ImageIcon(getClass().getResource("/play_tB.png")));
					TecladoM.pausa=false;
					GamePanel.musica.play(0, true);
					GamePanel.musica.loop();
					gp.pausa.setEnabled(false);
					gp.pausa.setEnabled(true);
				}
				else {
					gp.pausa.setIcon(new ImageIcon(getClass().getResource("/stop_tB.png")));
					TecladoM.pausa=true;
					GamePanel.musica.stop();
				}
		}
		});
   }
}