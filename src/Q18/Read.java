package Q18;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Read {
	public static void main(String[] args) {
		File file=new File("Q2.txt");
		 try {
			Scanner sc=new Scanner(file);
			while (sc.hasNext()) {
				String string = (String) sc.next();
				System.out.println(string);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
	}
}			
