package GUI_AWT;

import java.awt.Frame;
import java.awt.Label;

public class LabelExample {
public static void main(String[] args) {
	
	Frame f= new Frame();
	f.setSize(500,500);
	f.setLayout(null);
	f.setVisible(true);
	f.setTitle("Label Example");
	
	Label l1, l2;
	l1= new Label("First Name");
	l1.setBounds(50, 150, 100, 30);
	
	l2= new Label("last Name");
	l2.setBounds(50, 110, 100, 30);
	f.add(l1);
	f.add(l2);
	
}
}
