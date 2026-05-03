package Q18;

import java.io.File;
import java.io.IOException;

public class Create {
	public static void main(String[] args) {
		File file=new File("Q2.txt");
		
		try {
			file.createNewFile();
			System.out.println("file created");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
