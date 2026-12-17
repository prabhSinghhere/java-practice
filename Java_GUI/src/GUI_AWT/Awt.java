package GUI_AWT;

import java.awt.Button;
import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Awt {
public static void main(String[] args) {
	Frame f= new Frame();
	
	f.setSize(400, 400);
	f.setLayout(null);
	f.setVisible(true);
	f.setTitle("Sample Page");
	
	Button b= new Button("click");
	b.setBounds(150, 150, 80, 30);
	f.add(b);
	f.addWindowListener(new WindowAdapter()
			{
		public void windowClosing(WindowEvent we)
		{
			System.exit(0);
		}
			});
}
}
