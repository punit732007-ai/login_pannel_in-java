package Rest_clases;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JWindow;



public class Sign_Loginip  {
	
	 
 public	 Sign_Loginip(){
		
		System.setProperty("sun.java2d.d3d", "false");
     JFrame f= new JFrame();
     f.setBounds(350,150,480,350);
     JPanel panel = new JPanel();
     panel.setLayout(null);
     
     
     JLabel label1 =new JLabel("Login OR Signup");
     JButton button1 = new JButton("Login"); 
     JButton button2 = new JButton("Signup");
     
     
     button1.setBounds(110, 210, 80, 20);
     button1.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			new login();
		}
	});
     
     button2.setBounds(290, 210, 80, 20);
     button2.addActionListener( new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			new registrtion();
		}
	});
     
     
     Font font=new Font("Login OR Signup", Font.BOLD, 42);
     label1.setFont(font);
     label1.setForeground(Color.RED);
     label1.setBounds(67, 10, 400, 50);
     
     
     panel.add(label1);
     panel.add(button1);
     panel.add(button2);
     
     panel.setBackground(new Color(42,42,42));
     f.add(panel);
     f.setVisible(true);
	}
}
