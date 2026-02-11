/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author macbookpro
 */
package Sneake;

import java.awt.Color; //maneja los colores de la interfaz grafica
import java.awt.Font; //especificar fuente 
import java.awt.Graphics; //metodos para el dibujo del componente grafico
import java.awt.event.ActionEvent; //paquete java.event que representa las acciones de los botones
import java.awt.event.ActionListener; //importa la interfaz de actionlistener en el que maneja las acciones
import java.awt.event.KeyAdapter; //proporciona metodos de los eventos del teclado
import java.awt.event.KeyEvent; //representa los movs del teclado
import java.util.Random; //genera figuras aleatorias

import javax.swing.ImageIcon;
import javax.swing.JOptionPane; //muestra los cuadros de dialogo
import javax.swing.JPanel; //organiza los componentes de la interfaz grafica
import javax.swing.Timer; //paquete javax.swing que programa los tiempos periodicos
import menu.Sonido;

public class Contenidojuego extends JPanel implements ActionListener { //implmenta interfaz de actionlistener
    public boolean pause;
    
    public static Sonido musica= new Sonido();//musica inicial objeto
    public static Sonido sonidoefectos= new Sonido();//musica efectos objeto
	//LA PANTALLA
    static final int PANTALLA =600; //constante pantalla que es el tamaño 600
    static final int CUADRITO_SIZE = 20; //constante cuadrito size de 20, tamaño de cada cuadrito 
    static final int CUADRITOS_EN_PARALELO = (int) PANTALLA / CUADRITO_SIZE; //calcula el numero total de cuadritos en una fila o columna diviendo el tamaño de pantalla con cada cuadro

    //LA SERPIENTE
    static final int TOTAL_CUERPO_SERPIENTE = PANTALLA * PANTALLA / CUADRITO_SIZE; //calcula el numero de cuadros que usara la serpiente de acuerdo al tamaño de pantalla y cuadrito
    int[] serpienteX = new int[TOTAL_CUERPO_SERPIENTE]; //arreglo de enteros en coordenada X para los cuadritos
    int[] serpienteY = new int[TOTAL_CUERPO_SERPIENTE]; //arreglo en coordenada Y
    int cuerpo_serpiente = 9; //iniciliza con 9 la longitud de la serpiente
    char direccion = 'd';//direccion d derecha de la serpiente

    //COMIDA
    int comidaX; //variable que almacena la coordenada X de la comida
    int comidaY; //x2
    //TIMER
     static final int DELAY =150;//declara constante delay-pausa con valor de 70 , milisegundos 
    boolean running = true; //indica si el juego se ejecuta
    Timer timer; //timer para programar los tiempos periodicos 
    //OTROS
    Random random = new Random(); //genera eventos aleatorios
    
    int puntaje = 0;
    int limitePuntaje = 200;
    
    Contenidojuego() {
        this.setFocusable(true); //que el panel del juego reciba el foco, captura eventos del teclado
    	this.addKeyListener(new Controles()); //maneja las entradas del teclado
    	this.setBackground(Color.cyan);
    	musica.play(5,true);
    	musica.loop();
    	iniciarJuego(); //inicializa el juego
    }

    public void reiniciarJuego() {
    	musica.stop();
    	musica.play(5,true);
        cuerpo_serpiente = 6; //longitud inicial de la serpiente en 6 segmentos
        direccion = 'd'; //direccion inicial a la derecha 
        running = true; //verifica si ejecuta
        puntaje = 0;
        serpienteX[0] = PANTALLA / 2; //la cabeza de la serpiente en el centro horizontal de la pantalla
        serpienteY[0] = PANTALLA / 2; //la cabeza en el centro vertical de la pantalla
        for (int i = 1; i < cuerpo_serpiente; i++) { //control de flujo for, int i=1 tipo entero en 1, bucle 1 menor que el cuerposerp, llamar el cuerpo
            serpienteX[i] = serpienteX[i - 1] - CUADRITO_SIZE; //asigna posicion en el eje X de i, se obtiene delante del segmento i-1 cada vez que se mueva
            serpienteY[i] = serpienteY[i - 1]; //asigna posicion eje Y y obtiene posicion tras posicion cuando se mueva la serpiente

        }
        agregarComida(); //colocar comida en posicion
    }

    public void iniciarJuego() {

        agregarComida(); //metodo para colocar la comida inicialmente
        timer = new Timer(DELAY, this); //timer con metodo actionPerformed que implementa actionlistener y cada delay en milisegundos
        timer.start(); //inicia el tiempo
    }
    public void agregarComida() {
        comidaX = random.nextInt(CUADRITOS_EN_PARALELO) * CUADRITO_SIZE; //calcula posicion aleatoria en eje X para la comida de acuerdo al tamaño de los cuadros de la serpiente
        comidaY = random.nextInt(CUADRITOS_EN_PARALELO) * CUADRITO_SIZE;// calcula la pos eje y-x2
    }
    public void moverSerpiente() {
        for (int i = cuerpo_serpiente; i > 0; i--) { //variable i con el cuerpo de serpiente, se ejecuta cuando decrementa, iteracion del bucle
            serpienteX[i] = serpienteX[i - 1]; //posicion eje X en i, va obteniendo la posicion por delante i-1
            serpienteY[i] = serpienteY[i - 1]; //posicion eje Y. x2

        }

        switch (direccion) { //estructura de la variable en casos 
            case 'd': //direccion a la derecha en la posicion x de la cabezaserp por el tamaño de un cuadro
                serpienteX[0] = serpienteX[0] + CUADRITO_SIZE; //x2, por el tamaño de un cuadro
                break;
            case 'a': //izquierda
                serpienteX[0] = serpienteX[0] - CUADRITO_SIZE; //decrementa posicion en el eje x de la cabeza
                break; 
            case 'w': //arriba
                serpienteY[0] = serpienteY[0] - CUADRITO_SIZE; //derecmenta la posicion en el eje Y
                break;
            case 's': //abajo
                serpienteY[0] = serpienteY[0] + CUADRITO_SIZE; //decrementa la posicion en el eje Y
                break;
        }
        
    }

    public void verComida() {
        if (serpienteX[0] == comidaX && serpienteY[0] == comidaY) { //si la cabeza de la serpiente coincide con las coordenadas de la comida X y Y
            cuerpo_serpiente++; //si coinciden incrementa la longitud de la serpiente
            puntaje += 10; 
            if (puntaje >= limitePuntaje) {
            	sonidoefectos.play(7,false);
                JOptionPane.showMessageDialog(this, "ERES UN GANADOR!!!!!!!!", "FELICITACIONES", JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            agregarComida(); //se llama a comida para ir poniendo mas en aleatorio
        } else {
                moverComidaAleatoriamente();
            }
        }
    }
    private void moverComidaAleatoriamente() {
    comidaX = random.nextInt(CUADRITOS_EN_PARALELO) * CUADRITO_SIZE;
    comidaY = random.nextInt(CUADRITOS_EN_PARALELO) * CUADRITO_SIZE;
repaint ();
    }
    
private boolean colisionConSerpiente() { //itera a traves del cuerpo de la serpiente
    for (int i = 1; i < cuerpo_serpiente; i++) { //verifica si la cabeza colisiona con otra parte del cuerpo
        if (serpienteX[0] == serpienteX[i] && serpienteY[0] == serpienteY[i]) { //se verifica la posicion de la cabeza, y si coincide con la pos de otra parte del cuerpo
            return true; // Hay colisión
        }
    }
    return false; // No hay colisión
}
  public void verColisiones() { //verifica las condiciones de la colision con los limites del juego
    if (serpienteX[0] < 0 || serpienteY[0] < 0 || serpienteX[0] > PANTALLA - CUADRITO_SIZE || serpienteY[0] > PANTALLA - CUADRITO_SIZE || colisionConSerpiente()) {
        //serpiente<0x y Y verifica si la cabeza esta fuera del limite superior e izquierdo del juego
        //pantalla x, limite derecho del area del juego
        //pantalla y, limite inferior
        //colision, verifica si se estrello con alguna parte del cuerpo
        running = false; //si alguna condicion anterior se cumple
    }
}


    @Override //anotacion, en actionlistener es un metodo que permite que clase o sub proporcione implementaciones
    public void actionPerformed(ActionEvent e) { //
        if (running || pause==false) { //si el juego esta ejecutando
            moverSerpiente(); 
            verComida();
            verColisiones();

        if (!running) { //se verifica si la variable booleana es falsa
            timer.stop(); //si el juego no se ejecuta se detiene el temporizador
            musica.stop();
            sonidoefectos.play(2,false);
            int choice = JOptionPane.showConfirmDialog(this, "PERDISTE ¿QUIERES VOLVER A JUGAR?", "TRY AGAIN", JOptionPane.YES_NO_OPTION);
//dialogo a eleccion del usuario
            if (choice == JOptionPane.YES_OPTION) { //se verifica si el usuario selecciono si
                reiniciarJuego(); //reinicia con el metodo
                timer.start(); //se renauda el juego
            } else {
                System.exit(0); //se termina la ejecucion
            }
        }
    }

    repaint();
}
    public void paintComponent(Graphics g) { //se llama autom si es necesario pintar el panel de juego
        super.paintComponent(g); //llama al metodo paintcomponent para realizar la pintura
           //DIBUJAR COMIDA
        ImageIcon fondo= new ImageIcon(getClass().getResource("/Apple.png"));
		g.drawImage(fondo.getImage(),comidaX-20,comidaY-20,60,60,null);//dibujo de la comida 
        //CABRZA SERP
        
        g.setColor(Color.red); //color cabeza serp
        g.fillRect(serpienteX[0], serpienteY[0], CUADRITO_SIZE, CUADRITO_SIZE);
     
      //CUERPO SERP
        g.setColor(Color.green);
    for (int i = 1; i < cuerpo_serpiente; i++) {
    	g.fillRect(serpienteX[i], serpienteY[i], CUADRITO_SIZE, CUADRITO_SIZE);
    }
       
            //PUNTAJE
            g.setColor(Color.blue); //color 
        g.setFont(new Font("Arial", Font.BOLD, 25)); //fiente del texto tamaño 25
    g.drawString("Puntaje: " + puntaje, 10, 20); //cadena del componente grafico del puntaje
    
    //INFO CREADORES
    g.setFont(new Font("Arial", Font.PLAIN, 14)); //tamaño de la fuente
    g.drawString("Creado por: SNEIDER MONSALVE y ALEJANDRA PATIÑO ", 10, PANTALLA - 8); //cadena creadores
    g.setColor(Color.green); //establece el color del cuerpo de la serp

    }
 public class Controles extends KeyAdapter { //manejar los eventos del teclado

        @Override //keypressed implementacion de keyadapter
        public void keyPressed(KeyEvent e) { //se llama cuando se presiona una tecla
        	int code= e.getKeyCode();//recibe la id de la tecla que se preciono y lo guarda en code
        	if (code == KeyEvent.VK_ESCAPE) {//si la ID tecla que se preciono es la misma que la Id de la tecla up
    			System.exit(0);
    		}
        	if (code == KeyEvent.VK_SPACE) {//si la ID tecla que se preciono es la misma que la Id de la tecla up
        		if(pause) {
        		pause=false;
        		timer.start();
        		}
        		else {
        		 pause=true;
        		 timer.stop();
        		}
    		}
 
            switch (e.getKeyChar()) { //evalua la tecla presionada
                case 'w': //si la tecla presionada es w
                	if(direccion!='s') {
                    direccion = 'w'; //establece la direccion arriba
                    musica.play(6,false);
                	}
                    break;
                case 'a': 
                	if (direccion!='d') {
                    direccion = 'a'; //si se presiona a es izquierda
                    musica.play(6,false);
                	}
                    break;
                case 's':
                	if(direccion!='w') {
                    direccion = 's'; //si se presiona s es abajo
                    musica.play(6,false);
                	}
                    break;
                case 'd':
                	if(direccion!='a') {
                    direccion = 'd'; //si es d es derecha
                    musica.play(6,false);
                	}
                    break;
            }

        }
    }
}