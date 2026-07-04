package Rest_clases;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileInputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class login 
{
	 private static String name,password;
 public	login(){
		
	System.setProperty("sun.java2d.d3d", "false");
JFrame f= new JFrame();
f.setBounds(350,150,480,350);
JPanel panel = new JPanel();
panel.setLayout(null);
JLabel label1 =new JLabel("Login Form");
JLabel label2 = new JLabel("Enter Name :- ");
JLabel label3 = new JLabel("Enter Password :- ");
JTextField field1 = new JTextField("enter your name");
JPasswordField field2 = new JPasswordField();
JButton button1 = new JButton("submit"); 
JButton button2 = new JButton("cancel"); 
Font font=new Font("Login Form", Font.BOLD, 42);
Font font1=new Font("Enter Name :- ", Font.BOLD, 20);
Font font2=new Font("Enter Password :- ", Font.BOLD, 20);
label1.setBounds(130, 10, 260, 50);
label2.setBounds(10, 90, 560, 45);
label3.setBounds(10, 150, 560, 45);
field1.setBounds(200, 90, 250, 29);
field2.setBounds(200, 150, 250, 29);
label1.setFont(font);
label2.setFont(font1);
label3.setFont(font2);
label1.setForeground(Color.RED);
label2.setForeground(Color.white);
label3.setForeground(Color.white);
button1.setBounds(180, 250, 80, 20);
button1.addActionListener(new ActionListener() {
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		name=field1.getText();
		password=field2.getText();
		
		try {
			FileInputStream fis = new FileInputStream("registration.dat");
			BufferedReader br = new BufferedReader(new InputStreamReader(fis));
			String line;
			
			while ((line = br.readLine()) != null) {
				String[] data = line.split(",");
				
				if (name.equals(data[0]) && password.equals(data[1])) {
					br.close();
					fis.close();
					JOptionPane.showMessageDialog(f, "Login Success ");
					new welcomepanel();
				
				}
			}
			
			br.close();
			fis.close();
			JOptionPane.showMessageDialog(f, "invalid input ");
			
		} catch (IOException ex) {
			
		}
	}
});
button2.setBounds(290, 250, 80, 20);
button2.addActionListener( new ActionListener() {
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		System.exit(0);
	}
});
panel.add(label1);
panel.add(label2);
panel.add(label3);
panel.add(field1);
field2.setEchoChar('*');
panel.add(field2);
panel.add(button1);
panel.add(button2);
panel.setBackground(Color.BLACK);

f.add(panel);
f.setVisible(true);
}

 }