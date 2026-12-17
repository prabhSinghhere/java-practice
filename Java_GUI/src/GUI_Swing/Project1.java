package GUI_Swing;

import javax.swing.JButton;
import javax.swing.JFrame;

public class Project1 {
public static void main(String[] args) {
	JFrame f = new JFrame("Project 1");
	JButton b = new JButton("Click here");
	b.setBounds(50, 100, 95, 30);
	f.add(b);
	f.setLayout(null);
	f.setSize(500,500);
	f.setVisible(true);
	
	
}
}
