package Q2;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Delete extends JFrame {

	JLabel label1;
	JTextField field1;
	JButton button1;
	
	public Delete() {
	
		setLayout(new FlowLayout());
		
		label1=new JLabel("id");
		field1=new JTextField(20);
		
		Pojo empPojo=new Pojo();
		button1=new JButton("submit");
		button1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				empPojo.setId(Integer.parseInt(field1.getText()));
				
				new OperationImp().deleteData(empPojo);
			}
		});
		
		add(label1);
		add(field1);
		add(button1);
		
		setSize(400,400);
		setVisible(true);
	}
}

