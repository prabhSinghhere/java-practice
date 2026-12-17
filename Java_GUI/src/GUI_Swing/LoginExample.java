package GUI_Swing;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginExample extends JFrame {

	public static void main(String[] args) {
		
	
	JLabel l1, l2;
	JTextField t1;
	JPasswordField p1;
	JCheckBox cd;
	JButton b1;
	
	JFrame f = new JFrame("Login Page");
	f.setSize(500,500);
	f.setLayout(null);
	f.setVisible(true);
	
	
	l1= new JLabel("User Name:");
	l1.setBounds(50, 60, 100, 30);
	t1= new JTextField("");
	t1.setBounds(150, 60, 100, 30);
	
	l2= new JLabel("Password: ");
	l2.setBounds(50, 120, 100, 30);
	p1= new JPasswordField("");
	p1.setBounds(150, 120, 100, 30);
	
	cd= new JCheckBox("Save Password");
	cd.setBounds(50, 180, 100, 30);
	
	b1= new JButton("Login");
	b1.setBounds(150, 180, 100, 30);
	
	f.add(l1);
	f.add(t1);
	f.add(l2);
	f.add(p1);
	f.add(b1);
	
	
}
}