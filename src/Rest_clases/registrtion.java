package Rest_clases;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class registrtion {
	 private static String name,password,email,gender,city_name;
          public registrtion()
          {
        	  System.setProperty("sun.java2d.d3d", "false");
     	     JFrame f= new JFrame();
     	     f.setBounds(350,120,410,390);
     	     JPanel panel = new JPanel();
     	     panel.setLayout(null);
     	     JLabel label1 =new JLabel("Registration Form");
     	     JLabel label2 = new JLabel("Enter Name :- ");
     	     JLabel label3 = new JLabel("Enter Password :- ");
     	     JLabel label4 = new JLabel("Gender :- ");
     	     JLabel label5 = new JLabel("City :- ");
     	     JLabel label6 = new JLabel("E-mail :- ");
     	     JTextField field1 = new JTextField("enter your name");
     	     JPasswordField field2 = new JPasswordField();
     	     JTextField field3 = new JTextField("enter your e-mail");
     	     JCheckBox box1 = new JCheckBox("male");
     	     JCheckBox box2 = new JCheckBox("female");
     	     JComboBox box = new JComboBox();
     	     String city[] = {"Hisar","Rohtak","Hansi","Panipat","Sirsa","Jind","Barwala","Sonipat"};
     	     
     	     JButton button1 = new JButton("submit"); 
     	     JButton button2 = new JButton("cancel"); 
     	     Font font=new Font("Registration Form", Font.BOLD, 32);
     	     Font font1=new Font("Enter Name :- ", Font.BOLD, 20);
     	     Font font2=new Font("Enter Password :- ", Font.BOLD, 20);
     	     Font font3=new Font("Gender :- ", Font.BOLD, 20);
     	     Font font4=new Font("City :- ", Font.BOLD, 20);
     	     Font font5=new Font("E-mail :- ", Font.BOLD, 20);
     	     label1.setBounds(50, 10, 560, 50);
     	     label2.setBounds(10, 90, 560, 45);
     	     label3.setBounds(10, 130, 560, 45);
     	     label4.setBounds(10, 170, 560, 45);
     	     label5.setBounds(10, 210, 560, 45);
     	     label6.setBounds(10, 250, 560, 45);
     	     field1.setBounds(210, 100, 150, 25);
     	     field2.setBounds(210, 140, 150, 25);
     	     field3.setBounds(210, 265, 150, 25);
     	     box1.setBounds(210, 180, 70, 30);
     	     box2.setBounds(300, 180, 70, 30);
     	     box.setBounds(210, 220, 70, 30);
     	     for (int i = 0; i < city.length; i++) {
     			box.addItem(city[i]);
     		}
     	     ButtonGroup group = new ButtonGroup();
     	     group.add(box1);
     	     group.add(box2);
     	     label1.setFont(font);
     	     label2.setFont(font1);
     	     label3.setFont(font2);
     	     label4.setFont(font3);
     	     label5.setFont(font4);
     	     label6.setFont(font5);
     	     label1.setForeground(Color.RED);
     	     label2.setForeground(Color.white);
     	     label3.setForeground(Color.white);
     	     label4.setForeground(Color.white);
     	     label5.setForeground(Color.white);
     	     label6.setForeground(Color.white);
     	     box1.setBackground(Color.black);
     	     box2.setBackground(Color.black);
     	     box1.setForeground(Color.white);
     	     box2.setForeground(Color.white);
     	     
     	     button1.setBounds(90, 315, 80, 20);
     	     button1.addActionListener(new ActionListener() {
     			
     			@Override
     			public void actionPerformed(ActionEvent e) {
     				// TODO Auto-generated method stub
     				name=field1.getText();
     				password=field2.getText();
     				email=field3.getText();
     				city_name=box.getSelectedItem().toString();
     				
     				gender="";
     				if(box1.isSelected())
     				{
     					gender="male";
     				}
     				else if(box2.isSelected())
     				{
     					gender="female";
     				}
     			
    				if (name.trim().isEmpty() || name.equals("enter your name") || 
    				    password.trim().isEmpty() || 
    				    email.trim().isEmpty() || email.equals("enter your e-mail") || 
    				    gender.equals("")) 
    				{
    					JOptionPane.showMessageDialog(f, "Please fill your details to register");
    					return; 
    				}
    				
     				
     				try {
						FileOutputStream fos = new FileOutputStream("registration.dat", true);
						
						String data = name + "," + password + "," + gender + "," + city_name + "," + email + "\n";
						byte[] dataBytes = data.getBytes();
						
						fos.write(dataBytes);
						fos.close();
						
						JOptionPane.showMessageDialog(f, "your registration is successfull");
						f.dispose();
						
					} catch (IOException ex) {
						JOptionPane.showMessageDialog(f, "error saving data");
					}
     			}
     		});
     	     button2.setBounds(270, 315, 80, 20);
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
     	     panel.add(label4);
     	     panel.add(label5);
     	     panel.add(label6);
     	     panel.add(field1);
     	     panel.add(field2);
     	     panel.add(field3);
     	     panel.add(button1);
     	     panel.add(button2);
     	     panel.add(box1);
     	     panel.add(box2);
     	     panel.add(box);
     	     panel.setBackground(Color.BLACK);
     	     
     	     f.add(panel);
     	     f.setVisible(true);
          }
}

