package Q2;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class Home extends JFrame{

	JMenuBar bar;
	JMenu menu1,menu2,menu3;
	JMenuItem item1,item2,item3,item4;
	
	public Home() {
		setLayout(new FlowLayout());
		bar=new JMenuBar();
		menu1=new JMenu("EMP");
		menu2=new JMenu("MANAGER");
		menu3=new JMenu("CEO");
		
		item1=new JMenuItem("insert");
		item1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				new Insert();
				
			}
		});
		item2=new JMenuItem("update");
		item2.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				new Update();
				
			}
		});
		item3=new JMenuItem("delete");
		item3.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				new Delete();
				
			}
		});
		item4=new JMenuItem("show");
		item1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				new Show();
				
			}
		});
		
		menu1.add(item1);
		menu1.add(item2);
		menu2.add(item3);
		menu3.add(item4);
		
		bar.add(menu1);
		bar.add(menu2);
		bar.add(menu3);
		
		add(bar);
		
		setSize(400,400);
		setVisible(true);
	}
	public static void main(String[] args) {
		new Home();
	}
}