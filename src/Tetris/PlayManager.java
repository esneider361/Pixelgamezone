package Tetris;
//crea la hub de juego o los cuadros de juego

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;



public class PlayManager {
    
	//Area principal del juego
	final int WIDHT=360;//tamaño del acho del area de juego
	final int HEIDHT=600;//tamaño del alto del area de juego
	public static int left_x;//indicador de area izquierdo
	public static int right_x;//indicador de area derecho
	public static int top_y;//indicador de area superior
	public static int bottom_y;//indicador de area inferior
	public static int comproGameOver;
	//bloques
	tbloque tbloqueactual;//crea una clase de tbloque llamada tbloque actual
	final int TBLOQUE_START_X;//dos variables para guardar sus x y iniciales
	final int TBLOQUE_START_Y;
	tbloque sigTbloque;//Siguiente bloque a caer//tbloque crea un objeto sigTbloque
	final int SIGTBLOQUE_X;//variables para guardar sus x y y iniciales
	final int SIGTBLOQUE_Y;
	public static ArrayList<bloque> StaticBloques = new ArrayList<>();//mantener estatico a los t bloques que caen y guardarlos
	
	//otros
	public static int interCaida= 60; //intervalo de caida a 60 fotogramas
	public boolean GameOver;
	
	//efectos
	boolean efectoContadorCaidaOn;
	int ContadorDefecto;
	ArrayList<Integer> efectoY= new ArrayList<>(); 
	
	//Score 
	int level =1;
	int lines;
	int score;
	
	public PlayManager(){//constructor
		//configuracion frame principzl del area de juego
		left_x=(GamePanel.WIDTH/2)+250-(WIDHT/2);//1280/2-360/2=460
		right_x=(left_x+WIDHT);//460+360=820
		top_y=50;
		bottom_y=top_y+HEIDHT;//50+600=650
		comproGameOver=HEIDHT-550; 
		//posicion inicial de los bloques
		TBLOQUE_START_X = left_x + (WIDHT/2)- bloque.SIZE;//aparece centrado en el area x
		TBLOQUE_START_Y = top_y + bloque.SIZE;//aparece arriba
		
		SIGTBLOQUE_X= right_x + 175;//aparece en el cuadro de preview
		SIGTBLOQUE_Y= top_y + 500;//apaarece en ele cuadro de preview
		
		//iniciando los bloques
		tbloqueactual = tomabloque();//guarda en bloque actual el tetrabloque que le add el metodo tomabloque
		tbloqueactual.setXY(TBLOQUE_START_X, TBLOQUE_START_Y);//recibe en su metodo setXY las posiciones iniciales
		sigTbloque = tomabloque();
		sigTbloque.setXY(SIGTBLOQUE_X, SIGTBLOQUE_Y);
	}
	private tbloque tomabloque() {//metodo privado para devolver un tipo de tetrabloque de los 7 posibles
		tbloque tbloqu = null;
		int i= new Random().nextInt(7);
		switch(i) {
		case 0: tbloqu = new bloque_Barra();break;
		case 1: tbloqu = new bloque_Cuadro();break;
		case 2: tbloqu = new bloque_L1();break;
		case 3: tbloqu = new bloque_L2();break;
		case 4: tbloqu = new bloque_T();break;
		case 5: tbloqu = new bloque_Z1();break;
		case 6: tbloqu = new bloque_Z2();break;
		}
		return tbloqu;
	}
	public void update() {
		if(tbloqueactual.activaCaida == false) {//si la caida del tbloque actual esta activa
			StaticBloques.add(tbloqueactual.b[0]);//añade los bloques del arreglo StaticBloques a tbloqusactual
			StaticBloques.add(tbloqueactual.b[1]);
			StaticBloques.add(tbloqueactual.b[2]);
			StaticBloques.add(tbloqueactual.b[3]);
			//compueba el game over
			for(int i=0;i<PlayManager.StaticBloques.size();i++) { 
			if(StaticBloques.get(i).y==comproGameOver) {//si la posicion actual del bloque es igual a la posicion inicial del bloque
				GameOver=true;//variable a true
				GamePanel.musica.stop();
				GamePanel.sonidoefectos.play(2, false);//sonido game over
			}
			tbloqueactual.desactivar = false;//se actualiza despues de los 45 frames y se bloquea
			}
			//remplaza el tbloqueactual con sigTbloque
			tbloqueactual = sigTbloque;//igualasmos el bloque actual con el siguiente bloque
			tbloqueactual.setXY(TBLOQUE_START_X, TBLOQUE_START_Y);// ñle damos su posicion inicial al bloque actual
			sigTbloque = tomabloque();//elegimos el siguiente bloque y lo colocamos en sigTbloque
			sigTbloque.setXY(SIGTBLOQUE_X, SIGTBLOQUE_Y);//le damos su posicion de sigTbloque
			comElimLineas();//para cuando actualize se compruebe para eliminar las lineas con el metodo
		}
		else {
		tbloqueactual.update();//para que se actualize desde el metodo update;
	    }
	}
	private void comElimLineas() {//metodo para comprovar uha line a la parte de abajo
		int x= left_x;//variables para comprobar
		int y= top_y;
		int contadorB=0;
		int LineaContador =0;
		
		
		while(x<right_x && y < bottom_y) {//minetras x sea menor a el indicador right_x y Y sea menor a bttom_y//parte inferior se comprueba
			for(int i=0; i <StaticBloques.size(); i++) {//escaneamos los bloques estaticos en el area
				if(StaticBloques.get(i).x == x && StaticBloques.get(i).y == y) {//si los bloques estaticos son iguales a X y Y
					//incrementa el contador de bloque
					contadorB++;//aumenta el contador de bloques
				}
		}
        x += bloque.SIZE;//se suma desde left_x que esta en x un bloque
			
		if(x == right_x) {//si x se convierte en right_x 
			if(contadorB == 12) {//si la linea comprobada tiene 12 bloques estaticos 
				efectoContadorCaidaOn=true;//la variable contador del efecto en true
				efectoY.add(y);//añadimos y al arreglo efectoY
				for(int i = StaticBloques.size()-1; i> -1;i--) {//scanea hacia atras los bloques de la liena inferior
					if(StaticBloques.get(i).y == y) {//compara si los bloques obtenidos con get y la variable scanner i con lo que hay en y
						StaticBloques.remove(i);//remueve los bloques en la variable i scaneada
					}
				}
				//despues de cortar lineas 
				LineaContador++;
				lines++;
				
				//velocidad de caida por nivel
				//cada cierto linea de score se aunmeta la velocidad
				// 1 is teh fastest
				if(lines % 8 == 0 && interCaida > 1) {//cada 10 lineas baja el intervalo de caida
					level++;//aumenta el nivel
					if(interCaida > 10){ //si el intervalo es mayor a 10
						interCaida -= 10;//baja 10 en 10
					}
					else {
						interCaida -= 1;//baja de 1 en 1
					}
				}
				
				// la caida de la linea superior hasta abajo
				for(int i = 0;i<StaticBloques.size();i++) {//scanea los bloques de la linea superior
					if(StaticBloques.get(i).y < y) {//se revisa si la posicion y del StaticBloques es mayor que el y guardado
						StaticBloques.get(i).y += bloque.SIZE;//le suma a los bloques escaneados un bloque
					}  
				}
			}
			contadorB=0;//se reinicia el contador
			x = left_x;//devuelve a x a left_x
			y += bloque.SIZE;//se suma desde top_y en y un bloque
		}
	 }
		//añadir score 
		if (LineaContador > 0) {
			GamePanel.sonidoefectos.play(1,false);
			 int singleLineScore =10 * level;
			 score +=  singleLineScore * LineaContador;
		}
	}
	public void draw(Graphics2D g2) {//draw de play manager
		// dibujo el marco del area de juego
		g2.setColor(new Color(10, 72, 113));
		g2.fillRect(left_x-4,top_y-6,WIDHT+5,HEIDHT+10);//se dibija el marco del area de juego
		g2.setColor(new Color(162, 4, 108));//color
		g2.setStroke(new BasicStroke(7f));//ancho del trazos
		g2.drawRect(left_x-4,top_y-6,WIDHT+8,HEIDHT+10);//se dibija el marco del area de juego
		
		
		//marco lateral del juego(para ver siguiente figura en caer)
		
		int x = right_x + 100;
		int y =bottom_y -200;
		g2.setColor(new Color(10, 72, 113));//color
		g2.fillRect(x, y, 200, 200);
		g2.setColor(new Color(162, 4, 108));//color
		g2.drawRect(x, y, 200, 200);
		g2.setFont(new Font("04b", Font.PLAIN, 22));//configuracion de el tipo de letra, plano, tamaño
		g2.setColor(Color.WHITE);//color
		g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);//suavizado en el texto
		g2.drawString("SIGUIENTE", x+15, y+40);//texto y posición de este
		
		//dibujo del marco del score
		g2.setColor(new Color(10, 72, 113));//color
		g2.fillRect(x, top_y,250,300);
		g2.setColor(new Color(162, 4, 108));//color
		g2.drawRect(x, top_y,250,300);
		x += 40;
		y = top_y+90;
		g2.setColor(Color.WHITE);//color
		g2.setFont(new Font("04b", Font.PLAIN, 27));
		g2.drawString("Nivel: "+level, x, y); y+= 70;
		g2.drawString("Lineas: "+lines, x, y); y+= 70;
		g2.drawString("Score: "+score, x, y);		
	
		//dibujo de titulo
		x = WIDHT-320;
		y = HEIDHT-450;
		g2.setColor(Color.white);
		g2.setFont(new Font("04b", Font.PLAIN, 80));
		g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g2.drawString("TETRIZ",x+25,y);

		//dibujo de los nombre 
		x = WIDHT-320;
		y = HEIDHT-400;
		g2.setColor(Color.ORANGE);
		g2.setFont(new Font("04b", Font.PLAIN, 20));
		g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g2.drawString("by Alejandra P y Sneider M",x+25,y);
		
		//dibujo de tetrabloues
		if(tbloqueactual != null) {//si el tetrabloque es diferente de nulo
			tbloqueactual.draw(g2);//dibuja en su metodo draw el bloque con g2
		}
		//dibujo del siguiente tetrabloque
		sigTbloque.draw(g2);
		
		//dibujo de la matriz con el tetrabloque statico
		for(int i=0 ; i< StaticBloques.size(); i++) {//con este for escaneamos la matriz 
			StaticBloques.get(i).draw(g2);//con este le damos la variable de scanner i y la dibujamos con draw g2 
		}
		//dibujo del efecto
		if(efectoContadorCaidaOn) {
			ContadorDefecto++;
			g2.setColor(Color.red);//objeto g2 de color rojo
			for(int i =0;i<efectoY.size();i++) {//escanea con i 
				g2.drawRect(left_x, efectoY.get(i), WIDHT+2, bloque.SIZE+2);//dibuje rectangulos desde el in left_X la posision Y obtenida en el Array efectoY con el ancho WIDTH y el tamaño de un bloque
			}
			//reiniciar el contador el detector y el array
			if(ContadorDefecto == 20) {//cuando sea igual a 10
				efectoContadorCaidaOn = false;//variable a false
				ContadorDefecto = 0;//reinica el contador
			    efectoY.clear();//limpia el arreglo
			}
		}
		
		//dibujo game over
		g2.setFont(new Font("04b",Font.PLAIN,35));
		if(GameOver) {
			x = WIDHT/2+435;
			y = HEIDHT/2+32;
			g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
			g2.setColor(new Color(10, 72, 113));
			g2.fillRoundRect(x-15,y-45,300,60,20,20);
			g2.setColor(Color.red);
			g2.drawString("Game Over", x, y);
		}
	}
}
