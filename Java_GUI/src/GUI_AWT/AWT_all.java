package GUI_AWT;

import java.awt.Button;
import java.awt.Frame;
import java.awt.Label;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AWT_all {
public static void main(String[] args) {
	Frame f= new Frame();
    f.setSize(500, 500);
    f.setLayout(null);
    f.setVisible(true);
    f.setTitle("Awt Program");
    
    Button b= new Button("Button");
    b.setBounds(30, 150, 80, 30);
    f.add(b);
    
    Label l1, l2;
    l1= new Label("First Name");
    l1.setBounds(30, 50, 80, 30);
    
    
    l2=new Label("Last Name");
    l2.setBounds(30, 100, 80, 30);
    
    f.add(l1);
    f.add(l2);
    
    
    
    
    
    
    
	f.addWindowListener(new WindowAdapter()
	{
public void windowClosing(WindowEvent we)
{
	System.exit(0);
}
	});
    
}   		
}
