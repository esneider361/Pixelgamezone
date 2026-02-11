package menu;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.*;

public class MenuPrincipalP extends JPanel{
	public static final int WIDTH=1000;//tamaño del ancho del panel en WIDTH
	public static final int HEIDTH= 555;//tamaño del alto del panel en HEIDTH
	JButton btnSneake;
	JButton btnTetris;
	JButton btnPong;
	JButton btnSalir;
	JButton btnLogo;
	
	public MenuPrincipalP(){
		this.setPreferredSize(new Dimension(WIDTH,HEIDTH));//se le da le tamaño con dos variables creadas con JDimension
		this.setOpaque(false);
		this.setLayout(null);
		
		btnSneake=new JButton();
	    btnPong= new JButton();
	    btnTetris = new JButton();
	    btnSalir = new JButton();
	    btnLogo = new JButton();
	    
	    btnLogo.setIcon(new ImageIcon(getClass().getResource("/BackGround_m.png")));
	    btnLogo.setOpaque(false);
	    btnLogo.setContentAreaFilled(false);
	    btnLogo.setBorderPainted(false);
	    btnLogo.setBounds(5,5,633,394);
		this.add(btnLogo);
	    
	    btnTetris.setIcon(new ImageIcon(getClass().getResource("/btn_mT.png")));
	    btnTetris.setOpaque(false);
	    btnTetris.setContentAreaFilled(false);
	    btnTetris.setBorderPainted(false);
	    btnTetris.setFocusPainted(false);
		btnTetris.setBounds(60,480,350,150);
		this.add(btnTetris);
		
		btnSneake.setIcon(new ImageIcon(getClass().getResource("/btn_mS.png")));
		btnSneake.setOpaque(false);
		btnSneake.setContentAreaFilled(false);
		btnSneake.setBorderPainted(false);
		btnSneake.setFocusPainted(false);
		btnSneake.setBounds(520,470,300,200);
		this.add(btnSneake);
		
		btnPong.setIcon(new ImageIcon(getClass().getResource("/btn_mP.png")));
		btnPong.setOpaque(false);
		btnPong.setContentAreaFilled(false);
		btnPong.setBorderPainted(false);
		btnPong.setFocusPainted(false);
		btnPong.setBounds(950,450,300,200);
		this.add(btnPong);
		
		btnSalir.setIcon(new ImageIcon(getClass().getResource("/btn_mSL.png")));
		btnSalir.setOpaque(false);
		btnSalir.setContentAreaFilled(false);
		btnSalir.setBorderPainted(false);
		btnSalir.setFocusPainted(false);
		btnSalir.setBounds(1240,620,150,80);
		this.add(btnSalir);
	}
	public void paint(Graphics g) {//metodo con Graphics en componente g
		ImageIcon fondo= new ImageIcon(getClass().getResource("/BackGroundM.jpg"));
		g.drawImage(fondo.getImage(),0,0,getWidth(),getHeight(),this);
		super.paint(g);//inicia componente g
	}
}
	
