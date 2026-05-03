package Q25;

import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;


public class Main extends JFrame {
	JMenuBar bar;
	JMenu menu1,menu2,menu3;
	JMenuItem item1,item2,item3,item4,item5,item6,item7;
	
	public Main() {
		setLayout(new FlowLayout());
		bar=new JMenuBar();
		
		menu1=new JMenu("Home");
		menu2=new JMenu("Doctor");
		menu3=new JMenu("Patient");
		
		item1=new JMenuItem("About");
		item2=new JMenuItem("contact");
		item3=new JMenuItem("exit");
		item4=new JMenuItem("info");
		item5=new JMenuItem("Registration");
		item6=new JMenuItem("details");
		item7=new JMenuItem("billing");
		
		menu1.add(item1);
		menu1.add(item2);
		menu1.add(item3);
		menu2.add(item4);
		menu2.add(item5);
		menu3.add(item6);
		menu3.add(item7);
		
		bar.add(menu1);
		bar.add(menu2);
		bar.add(menu3);
		
		add(bar);
		
		
		setSize(400,400);
		setVisible(true);
	}

	public static void main(String[] args) {
		new Main();
		
	}
}
