package Q2;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Login extends JFrame{

	JLabel label1,label2;
	JTextField field1,field2;
	JButton b1,b2;
	
	public Login() {
		setLayout(new FlowLayout());
		
		label1=new JLabel("username");
		label2=new JLabel("password");
		
		field1=new JTextField(20);
		field2=new JTextField(20);
		b1=new JButton("Submit");
		b1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				try {
					ResultSet set = GetConnection.GetConnection().prepareStatement("select * from login").executeQuery();
					set.next();
					
					String uname=set.getString(1);
					String pass=set.getString(2);
					
					if(field1.getText().equals(uname) && field2.getText().equals(pass)) {
						new Home();
						System.out.println("Login success");
					}else {
						System.out.println("Invalid Creds");
					}
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		
		b2=new JButton("Reset");
		
		add(label1);
		add(field1);
		add(label2);
		add(field2);
		add(b1);
		add(b2);
		
		setVisible(true);
		setSize(400,400);
	}
	public static void main(String[] args) {
		new Login();
	}
}
