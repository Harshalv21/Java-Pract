package Q2;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;


public class Insert extends JFrame {

	JLabel label1,label2;
	JTextField field1,field2;
	JButton button1,button2;
	
	public Insert() {
		setLayout(new FlowLayout());
		
		label1=new JLabel("id");
		label2=new JLabel("name");
		
		field1=new JTextField(20);
		field2=new JTextField(20);
		
		Pojo empPojo=new Pojo();
		
		button1=new JButton("submit");
		button1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				empPojo.setId(Integer.parseInt(field1.getText()));
				empPojo.setName(field2.getText());
				
				new OperationImp().insertData(empPojo);
			}
		});
		button2=new JButton("reset");
		
		
		add(label1);
		add(field1);
		add(label2);
		add(field2);
		add(button1);
		add(button2);
		
		
		setSize(400,400);
		setVisible(true);
	}
	
}
