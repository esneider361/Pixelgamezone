package menu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import Pong.GameFrame;
import Sneake.Ventanajuego;
import Tetris.GameWindow;



public class MenuPrincipalF extends JFrame{
	public MenuPrincipalF() {
		this.setTitle("Menú de Inicio"); 
		this.setResizable(true);//si sera pude reajustar la pantalla o no
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//si se cierra la ventana se cierra el programa
		this.setExtendedState(MAXIMIZED_BOTH);
		this.setLocationRelativeTo(null);//para que la pantalla salga en la mitad de la pantalla
		MenuPrincipalP p= new MenuPrincipalP();
		this.add(p);
		this.setVisible(true);//para que se vea la
		
		p.btnPong.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				new GameFrame();
				dispose();
			}
			});
		p.btnTetris.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				new GameWindow();
				dispose();
			}
			});
		p.btnSneake.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				new Ventanajuego();
				dispose();
			}
			});
		p.btnSalir.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
			});
	 }
}
