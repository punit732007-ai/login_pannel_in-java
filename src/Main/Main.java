package Main;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JWindow;

import Rest_clases.Sign_Loginip;
import Rest_clases.login;


public class Main extends Thread {

	  JWindow window=new JWindow();
	   JProgressBar bar=new JProgressBar();
	   ImageIcon icon=new ImageIcon("C:\\Users\\punit\\eclipse-workspace\\Complete_Login_Panel\\src\\image\\panelloading.jpg");
	   JPanel panel=new JPanel(null);
	   JLabel label=new JLabel(icon);
	   Thread t;
	 Main() {
		// TODO Auto-generated method stub
		t=new Thread(this);
 		t.start();
 		 Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
 		int x = 612;
 		int y =  408;
            
              
              window.setLocation(145, 100);
              window.setBounds(100, 100, 612, 408);		 
 	 		  bar.setBounds(0, 388, 612, 20);
 	 	      label.setBounds(0, 0, 612, 408);
 	 		  panel.add(bar);	 
 	 		  panel.add(label);
 	 		  window.getContentPane().add(label);
 	 		
 	 		 window.add(panel);
 	 		 window.setSize(x, y);
 	 		 window.setVisible(true);
	}
	 public void run()
	 	{
	 		try {
	 			for(int i=0;i<=100;i++)
	 			{
	 				bar.setValue(i);
	 				bar.setStringPainted(true);
	 				t.sleep(50);
	 				if(i>=100)
	 				{
	 					window.setVisible(false);
	 					new Sign_Loginip();
	 				}
	 			}
	 			
	 		} catch (Exception e) {
	 			// TODO: handle exception
	 		}
	 	}
	 public static void main(String[] args) {
//	 		
	 		 
	 		 System.setProperty("sun.java2d.d3d", "false");	 
	 		 new Main();
	 		 
	 		 
	 	}

}
