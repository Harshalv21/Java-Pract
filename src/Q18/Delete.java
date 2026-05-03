package Q18;

import java.io.File;

public class Delete {
	public static void main(String[] args) {
		File file=new File("Q2.txt");
		
		if(file.delete()) {
			System.out.println("File deleted");
		}else {
			System.out.println("File not found");
		}
	}
}
