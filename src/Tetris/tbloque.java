package Tetris;

import java.awt.*;


//esta creara todos los tetra bloques
//superclase
public class tbloque {
	public bloque b[]= new bloque[4];//matriz b para guardar los bloques 
	public bloque tempB[] = new bloque[4];  //matriz tempB para guardar los bloques de vista anterior
	int contadorcaida = 0;//contador de caida
	public int direction= 1;//esto es para indicar las direcciones que tinen los tetrabloques que son 4
	public boolean izColision, derColision, abaColision;//variables para las colisiones de tipo bool
	public boolean activaCaida=true;
	public boolean desactivar;
	int contadorDesactivar=0;
	public void create(Color c){//metodo para guardar los bloques en cada parte de la matriz
		;//se guardan los bloques en cada seccion de la matriz b
		b[0]=new bloque(c);
		b[1]=new bloque(c);
		b[2]=new bloque(c);
		b[3]=new bloque(c);
		//se guardan los en bloques en cada seccion de la matriz tempB
		tempB[0]=new bloque(c);
		tempB[1]=new bloque(c);
		tempB[2]=new bloque(c);
		tempB[3]=new bloque(c);
	}
	public void setXY(int x, int y) {}//metodo para posicion de los tetrabloques
	public void updateXY(int direction) {//metodo para actualizar la rotacion de los tetrabloques
		comproRotacionColision();//comprobamos antes de de actualizar la rotacion 
		if(derColision == false && izColision == false && abaColision == false) {//si no estan activos
			this.direction = direction;//actulizacion de las posiciones de los bloques al rotar
			b[0].x=tempB[0].x;
			b[0].y=tempB[0].y;
			b[1].x=tempB[1].x;
			b[1].y=tempB[1].y;
			b[2].x=tempB[2].x;
			b[2].y=tempB[2].y;
			b[3].x=tempB[3].x;
			b[3].y=tempB[3].y;	
		}
		
	}//metodos para cambiar posicion de los tetrabloques
	public void direccion1() {}
	public void direccion2() {}
	public void direccion3() {}
	public void direccion4() {}
	//para comprobar la colision con moviento, rotacion y con los bloques estaticos
	public void comproMovimientoColision() {
		izColision = false;
		derColision = false;
		abaColision = false;
		
		//chequea la colision cuando rota con los tetrabloques estaticos con el array
		comprobloquesStaticoColision();//antes de comprobar la de las paredes
		//comprobar el frame de colision
		//pared izquierda
		for(int i = 0; i < b.length; i++) {//mientras se crea un iterador para comprobar la posicion para que se ejeucute en funcion de su 
			if(b[i].x == PlayManager.left_x) {//si la posicion de la matriz b en x es igual a el indicador left x de PlayManager 
				izColision = true;//el valor de la variable en verdadero 
			}
		}
		//comprobar el frame de colision
		//pared derecha
		for(int i = 0; i < b.length; i++) {//mientras se crea un iterador para comprobar la posicion para que se ejeucute en funcion de su 
			if(b[i].x + bloque.SIZE == PlayManager.right_x) {//si la posicion del objeto b en x + el tamaño del bloque es igual a el indicador right_x de PlayManager 
				derColision = true;//el valor de la variable en verdadero 
			}
		}
		//comprobar el frame de colision
		//piso
		for(int i = 0; i < b.length; i++) {//mientras se crea un iterador para comprobar la posicion para que se ejeucute en funcion de su 
			if(b[i].y + bloque.SIZE == PlayManager.bottom_y) {//si la posicion del objeto b en x + el tamaño del bloque tiene la misma posicion de indicador bottom_x de PlayManager 
			    abaColision = true;//el valor de la variable en verdadero 
			}
			
		}
	}
	public void comproRotacionColision() {
		izColision = false;
		derColision = false;
		abaColision = false;
		//chequea la colision cuando rota con los tetrabloques estaticos con el array
		comprobloquesStaticoColision();//antes de comprobar la de las paredes
		//comprobar el frame de colision
		//pared izquierda
		for(int i = 0; i < b.length; i++) {//mientras se crea un iterador para comprobar la posicion para que se ejeucute en funcion de su 
			if(tempB[i].x < PlayManager.left_x) {//si la posicion de la matriz b en x es igual a el indicador left x de PlayManager 
				izColision = true;//el valor de la variable en verdadero 
			}
		}
		//comprobar el frame de colision
		//pared derecha
		for(int i = 0; i < b.length; i++) {//mientras se crea un iterador para comprobar la posicion para que se ejeucute en funcion de su 
			if(tempB[i].x + bloque.SIZE > PlayManager.right_x) {//si la posicion del objeto b en x + el tamaño del bloque es igual a el indicador right_x de PlayManager 
				derColision = true;//el valor de la variable en verdadero 
			}
		}
		//comprobar el frame de colision
		//piso
		for(int i = 0; i < b.length; i++) {//mientras se crea un iterador para comprobar la posicion para que se ejeucute en funcion de su 
			if(tempB[i].y + bloque.SIZE > PlayManager.bottom_y) {//si la posicion del objeto b en x + el tamaño del bloque tiene la misma posicion de indicador bottom_x de PlayManager 
			    abaColision = true;//el valor de la variable en verdadero 
			}
		}
	}
    public void comprobloquesStaticoColision() {
    	for(int i=0;i<PlayManager.StaticBloques.size();i++) {//scaneamos los bloques estaticos
    		int obbloqueX= PlayManager.StaticBloques.get(i).x;//obtenemos la posicion en x de los bloques
    		int obbloqueY= PlayManager.StaticBloques.get(i).y;//obtenemos la posiicion y de los bloques
    		
    		//chequeamos la colision de abajo
    	    for(int ii= 0; ii<b.length; ii++) {//escaneamos los bloques
    		if(b[ii].y + bloque.SIZE == obbloqueY && b[ii].x == obbloqueX) {//si el bloque que cae tiene la misma posicion del bloque estatico en X y Y
    			abaColision = true;	//variable a true
    		}
    	}
    	    //chequeamos la colision en de la izquierda
    	    for(int ii=0; ii<b.length; ii++) {
    		if(b[ii].x - bloque.SIZE == obbloqueX && b[ii].y == obbloqueY) {
    			izColision= true;
            }
        }	
    	  //chequeamos la colision en de la derecha
    	    for(int ii=0; ii<b.length; ii++) {
    		if(b[ii].x + bloque.SIZE == obbloqueX && b[ii].y == obbloqueY) {
    			derColision= true;
            }
        }	
    }
   }
	//actualizacion de pantalla

	public void update() {
		if(desactivar) {
			desactivador();
		}
		//Movimiento con teclado
		if(TecladoM.spacepress) {//espacio
				switch(direction){//un switch con la variable direction para llamar las direcicones
				case 1: direccion2();break;
				case 2: direccion3();break;
				case 3: direccion4();break;
				case 4: direccion1();break;
				}
			TecladoM.spacepress=false;//devuelve la varible de comprobacion a falso	
			GamePanel.sonidoefectos.play(3,false);
			}
		comproMovimientoColision();//se llama la funcion que comprueba las coliciones antes de los movimintos
        if(TecladoM.abapress) {//
        	if (abaColision == false) {
        		b[0].y+=bloque.SIZE;
    			b[1].y+=bloque.SIZE;
    			b[2].y+=bloque.SIZE;
    			b[3].y+=bloque.SIZE;
    			//reiniciar el contador de caida
    			contadorcaida=0;
    			//devolver el valor de la variable a false
    			TecladoM.abapress=false;
        	}	
		}
        if(TecladoM.izpress) {
        	if(izColision == false) {
        		b[0].x-=bloque.SIZE;
    			b[1].x-=bloque.SIZE;
    			b[2].x-=bloque.SIZE;
    			b[3].x-=bloque.SIZE;
    			//devolver el valor de la variable a false
    			TecladoM.izpress=false;
        	}
		}
        if(TecladoM.derpress) {
        	if (derColision == false) {
        		b[0].x+=bloque.SIZE;
    			b[1].x+=bloque.SIZE;
    			b[2].x+=bloque.SIZE;
    			b[3].x+=bloque.SIZE;
    			//devolver el valor de la variable a false
    			TecladoM.derpress=false;
        	}
		}
        if(abaColision) {
        	if(desactivar == false) {//antes de ser verdadera activamos el sonido del efecto de colision
        		GamePanel.sonidoefectos.play(4, false);
        	}
        	desactivar= true;
        }
        else {
		//caida
		contadorcaida ++;//cada 60 frames se suma a el contador de caida 1
		if(contadorcaida == PlayManager.interCaida) {//para que caida al timepo que el intervalo de caida
				b[0].y += bloque.SIZE;
				b[1].y += bloque.SIZE;
				b[2].y += bloque.SIZE;
				b[3].y += bloque.SIZE;
				contadorcaida = 0;
			}
		}
	}
    public void desactivador() {//funcion para desactivacion de caida
	contadorDesactivar++;
	
	//esperar 45 frames para desactivar la caida 
	if (contadorDesactivar == 45 ) {//se compara a 55
		contadorDesactivar = 0;//devuleve el contador a 0
		comproMovimientoColision();//chequea si la colision inferior tovia colisiona
		
		if(abaColision) {//si la colision esta activa
		   activaCaida = false;
		}
	}
}
	public void draw(Graphics2D g2) {//dibuja
		g2.setColor(b[0].c);//color que configuramos en los bloques
		int margin=2;//margen 2px
		//dibuja un rectangulo con la posicion xy y el tamaño dados en las clases y le suma a las posicion una margen
		//y se la resta * 2 a el tamaño para reajustar;
		g2.fillRect(b[0].x, b[0].y, bloque.SIZE-(margin*2), bloque.SIZE-(margin*2));
		g2.fillRect(b[1].x, b[1].y, bloque.SIZE-(margin*2), bloque.SIZE-(margin*2));
		g2.fillRect(b[2].x, b[2].y, bloque.SIZE-(margin*2), bloque.SIZE-(margin*2));
		g2.fillRect(b[3].x, b[3].y, bloque.SIZE-(margin*2), bloque.SIZE-(margin*2));
		
	}

}
