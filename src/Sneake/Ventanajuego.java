/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author macbookpro
 */
package Sneake; //clase ventanajuego en el paq snake

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame; //se crea la ventana del juego
import javax.swing.SpringLayout;

import menu.MenuPrincipalF;

public class Ventanajuego extends JFrame { //declara la clase, para la ventana jframe, se hereda la clase;
	public static final int WIDTH=1000;//tamaño del ancho del panel en WIDTH
	public static final int HEIDTH= 555;//tamaño del alto del panel en HEIDTH
	Contenidojuego cj=new Contenidojuego();
	Contenedor cnt= new Contenedor();
	SpringLayout calculador= new SpringLayout();
	
     
   public Ventanajuego(){ 
        this.setTitle("SNAKE"); //titulo de la ventana SNAKE
		this.setResizable(false);//si sera pude reajustar la pantalla o no
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//si se cierra la ventana se cierra el programa
		this.setExtendedState(MAXIMIZED_BOTH);
		this.setLocationRelativeTo(null);//para que la pantalla salga en la mitad de la pantalla
		
		cj.setPreferredSize(new Dimension(Contenidojuego.PANTALLA,Contenidojuego.PANTALLA));
		this.add(cnt,BorderLayout.CENTER);
		
		
		calculador.putConstraint(SpringLayout.HORIZONTAL_CENTER,cj,0,SpringLayout.HORIZONTAL_CENTER,cnt);
		calculador.putConstraint(SpringLayout.VERTICAL_CENTER,cj,0,SpringLayout.VERTICAL_CENTER,cnt);
		
		calculador.putConstraint(SpringLayout.SOUTH,cnt.exit,0,SpringLayout.SOUTH,cnt);
		calculador.putConstraint(SpringLayout.NORTH,cnt.reiniciar,0,SpringLayout.NORTH,cnt);
		calculador.putConstraint(SpringLayout.SOUTH,cnt.pausa,0,SpringLayout.SOUTH,cnt);
		calculador.putConstraint(SpringLayout.EAST,cnt.pausa,0,SpringLayout.EAST,cnt);
		
		
		
		cnt.setLayout(calculador);
		cnt.add(cj);
		
		this.setVisible(true);//para que se vea la
		
		cnt.pausa.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(cj.pause) {
	        		cj.pause=false;
	        		cj.timer.start();
	        		Contenidojuego.musica.play(5,false);
	        		}
	        		else {
	        		 cj.pause=true;
	        		 cj.timer.stop();
	        		 Contenidojuego.musica.stop();
	        		}
			}
			});
		cnt.reiniciar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cj.timer.stop();
				Contenidojuego.musica.stop();
				cj.reiniciarJuego();
				cj.timer.start();
				Contenidojuego.musica.play(5,false);
			}
			});
		cnt.exit.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cj.timer.stop();
				Contenidojuego.musica.stop();
				new MenuPrincipalF();
				dispose();
			}
			});
    }
}
 
