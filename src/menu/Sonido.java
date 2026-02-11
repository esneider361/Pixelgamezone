package menu;

import java.net.URL;

import javax.sound.sampled.*;
import javax.sound.sampled.LineEvent.Type;

public class Sonido {
	Clip musicClip;
	
	URL url[]= new URL[10];//matriz url para las direcciones de los archivos dentro del code
	
	public Sonido() {//direcciones 
		url[0]=getClass().getResource("/white-labyrinth-active.wav");
		url[1]=getClass().getResource("/delete line.wav");
		url[2]=getClass().getResource("/Gameover.wav");
		url[3]=getClass().getResource("/rotation.wav");
		url[4]=getClass().getResource("/touch floor.wav");
		url[5]=getClass().getResource("/Snake_musica.wav");
		url[6]=getClass().getResource("/direccion_efS.wav");
		url[7]=getClass().getResource("/You-Win.wav");
		url[8]=getClass().getResource("/Chinese-Music.wav");
				
	}
	public void play(int i, boolean musica) {//obtener una plantilla que obtiene las cansiones con i y un boolenao misic
		try {
			AudioInputStream ais = AudioSystem.getAudioInputStream(url[i]);//guarada el audio en ais
			Clip clip = AudioSystem.getClip();//guarda el clip el audio
			
			
			if(musica) {//si e l clip no es un efecto de sonido
				musicClip= clip;//lo guarda en music clip
			}
			
			clip.open(ais);
			//liberar espacio de memoria cada que se acaba el audio
			clip.addLineListener(new LineListener() {
				public void update(LineEvent event) {
					if(event.getType() == Type.STOP) {
						clip.close();
					}
				}
				
			});
			ais.close();
			clip.start();
		}catch(Exception e) {
			
		}
	}
	//loop para la cancion principal
	public void loop() {
		musicClip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	public void stop() {
		musicClip.stop();
		musicClip.close();
	}

}
