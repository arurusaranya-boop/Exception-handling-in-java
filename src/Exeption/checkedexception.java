package Exeption;
import java.io.*;
public class checkedexception {
	public static void main(String[] args) {
		try {
			FileReader file=new FileReader("student.txt");
			System.out.println("file open by saranya");
			file.close();
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}

}
