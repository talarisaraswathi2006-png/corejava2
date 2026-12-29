package IOException;
import java.io.*;
public class IOexception_Method {
	public static void main(String[] args) {
		try {
			FileReader file =new FileReader("Student.txt");
			System.out.println("file open bt Nandhu");
			file.close();
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}
	

}
