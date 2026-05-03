package Q2;

import java.awt.BorderLayout;
import javax.swing.*;

public class Show extends JFrame {

    JTable table;

    public Show(Object[][] data) {

        String[] columns = {"ID", "Name"};

        table = new JTable(data, columns);

        add(new JScrollPane(table), BorderLayout.CENTER);

        setSize(400, 400);
        setVisible(true);
    }
    public static void main(String[] args) {
		new Show(data);
	}
}