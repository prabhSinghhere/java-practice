package GUI_AWT;

import java.awt.Button;
import java.awt.Checkbox;
import java.awt.Choice;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.List;




public class Register_GUI_AWT {

 public static void main(String[] args) {
  Frame f = new Frame();

  f.setSize(600, 800);
  f.setLayout(null);
  f.setVisible(true);
  f.setTitle("Register Page");

  Label l1, l2, l3, l4, l5, l6;

  TextField t1, t2;

  Choice c;
 

  Checkbox b1, b2, b3;
  TextArea ta;
  Button bu;

  l1 = new Label("Name :");

  l1.setBounds(50, 60, 100, 30);
  t1 = new TextField("");
  t1.setBounds(150, 60, 200, 30);

  l2 = new Label("Regd NO :");

  l2.setBounds(50, 120, 100, 30);
  t2 = new TextField("");
  t2.setBounds(150, 120, 200, 30);

  l3 = new Label("Year :");
  l3.setBounds(50, 180, 80, 30);
  c = new Choice();
  c.setBounds(150, 180, 200, 30);
  c.add("I-YEAR");
  c.add("II-YEAR");
  c.add("III-YEAR");
  c.add("IV-YEAR");
  
  l4 = new Label("Branch :");

  l4.setBounds(50, 240, 100, 30);
  List s1 = new List(4);
  s1.setBounds(150, 240, 200, 80);
  
  s1.add("CSE");
  s1.add("ME");
  s1.add("ECE");
  s1.add("EEE");
  s1.add("CIVIL");
  
  l5 = new Label("Subjects :");

  l5.setBounds(50, 330, 100, 35);
  
  b1 = new Checkbox("C/C++");
  b1.setBounds(150, 330, 60, 35);
  
  b2 = new Checkbox("JAVA");
  b2.setBounds(220, 330, 43, 35);
  
  b3 = new Checkbox("HTML");
  b3.setBounds(290, 330, 45, 35);
  
  
  l6 = new Label("Address :");

  l6.setBounds(50,390, 100, 30);
  
  ta = new TextArea();
  ta.setBounds(150, 390, 200, 40);
  
  bu = new Button("Submit");
  bu.setBounds(150, 480, 100, 30);
  
  f.add(l1); f.add(l2); 
  f.add(l3);
  f.add(l4);
  f.add(l5);
  f.add(l6);
  f.add(t1);
  f.add(t2);
  f.add(c);
  f.add(s1);
  f.add(b1);
  f.add(b2);f.add(b3);
  f.add(ta);
  f.add(bu);
  
	f.addWindowListener(new WindowAdapter()
	{
public void windowClosing(WindowEvent we)
{
	System.exit(0);
}
	});
 }

}