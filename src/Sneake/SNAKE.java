/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Sneake;

import javax.swing.SwingUtilities;

/**
 *
 * @author macbookpro
 */
public class SNAKE {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() { //swingutilities para operaciones de eventos (hilos)
            @Override //implementacion interfaz
            public void run() { //ejecucion de evento swing
                new Ventanajuego(); //crea menuinicio, ventana y panel del inicio 
            }
        });
    }
}
