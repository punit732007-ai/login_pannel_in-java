package Rest_clases;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class welcomepanel {
	public	welcomepanel() 
	{
		JFrame f = new JFrame();
		f.setBounds(100, 100, 1100, 250);
		JPanel panel= new JPanel();
		panel.setLayout(null);
		JLabel label= new JLabel(" Welcome User this is the start of a new era.");
		JLabel label1= new JLabel(" Where i m try to build a new era of Softwares. ");
		JButton button = new JButton("cancel"); 
		Font f1 = new Font(" Arial", Font.BOLD, 42);
		Font f2 = new Font("Arial", Font.BOLD, 42);
		label.setFont(f1);
		label1.setFont(f2);
		label.setForeground(Color.white);
		label1.setForeground(Color.white);
		
		label.setBounds(90, 0, 1100, 50);
		label1.setBounds(70, 50, 1100, 50);
		panel.setBounds(100, 100, 1100, 250);
		panel.setBackground(Color.black);
		button.setBounds(520, 150, 80, 20);
		button.addActionListener( new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.exit(0);
			}
		});
		
		panel.add(label);
		panel.add(label1);
		panel.add(button);
		panel.setVisible(true);
		f.add(panel);
		panel.setVisible(true);
		f.setVisible(true);
		
	}
}
