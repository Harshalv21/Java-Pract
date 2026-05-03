package Q18;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Write {
	public static void main(String[] args) {
		File file=new File("Q2.txt");
		
		try {
			FileWriter write=new FileWriter(file);
			write.write("HArsha");
			write.close();
			System.out.println("written");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
