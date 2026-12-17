package com.gui.student;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.*;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;



public class StudentGUI {
	
	static final String URL = "jdbc:mysql://localhost:3306/student_db_1";
	static final String USER ="root";
	static final String PASS = "prabh144210";
	
	public static void main(String[] args) {
		
		JFrame frame = new JFrame("Student Management");
		frame.setSize(400, 350);
		frame.setLayout(null);
		frame.setVisible(true);
		
		
		JLabel l1= new JLabel("Name: ");
		l1.setBounds(30, 30, 100, 25);
		frame.add(l1);

		JLabel l2= new JLabel("Email: ");
		l2.setBounds(30, 70, 100, 25);
		frame.add(l2);
		
		JTextField tx = new JTextField();
		tx.setBounds(130, 30, 200, 25);
		frame.add(tx);
		
		JTextField tx1 = new JTextField();
		tx1.setBounds(130, 70, 200, 25);
		frame.add(tx1);
		
		JButton bt = new JButton("Insert");
		bt.setBounds(30, 120, 90, 30);
		bt.setBackground(Color.gray);
		frame.add(bt);
		
		JButton bt1 = new JButton("View");
		bt1.setBounds(140, 120, 90, 30);
		bt1.setBackground(Color.gray);
		frame.add(bt1);
		
		JButton bt2 = new JButton("Delete by Name");
		bt2.setBounds(240, 120, 130, 30);
		bt2.setBackground(Color.gray);
		frame.add(bt2);
		
		JTextArea ar= new JTextArea();
		ar.setBounds(30, 170, 320, 100);
		frame.add(ar);
		
		//insert
		bt.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				String name = tx.getText();
				String email = tx1.getText();
				try		
				{
					Connection con =  DriverManager.getConnection(URL,USER,PASS);
					PreparedStatement ps = con.prepareStatement("insert into student(name,email) values(?,?)");
					ps.setString(1, name);
					ps.setString(2, email);
					ps.executeUpdate();
					JOptionPane.showMessageDialog(frame, "Student Added");
			con.close();		
				}
				catch(Exception ex)
				{
					ex.printStackTrace();
				}
			}
		});
		
		//view
		bt1.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
			
				try
				{
					Connection con =  DriverManager.getConnection(URL,USER,PASS);
					Statement ps = con.createStatement();
					ResultSet rs = ps.executeQuery("select * from student");
					StringBuilder sb = new StringBuilder();
					while(rs.next())
					{
						sb.append("ID:").append(rs.getInt("id"))
						.append("Name:").append(rs.getString("name"))
						.append("ID:").append(rs.getString("email")).append("\n");
					}
					ar.setText(sb.toString());
				}
				
				catch(Exception ex)
				{
					ex.printStackTrace();
				}
			}
		});
		//Delete page
		bt2.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent e)
			{
				String DeleteName = tx.getText();
				
				try
				{
					Connection con =  DriverManager.getConnection(URL,USER,PASS);
					PreparedStatement ps = con.prepareStatement("delete from student where name = ?");
					ps.setString(1, DeleteName);
					int rows =ps.executeUpdate();
					JOptionPane.showMessageDialog(frame, rows +"student(s) Delete");
				}
				
				catch(Exception ex)
				{
					ex.printStackTrace();
				}
			}
		});
		
	}

}
