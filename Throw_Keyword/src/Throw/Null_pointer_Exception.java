package Throw;

public class Null_pointer_Exception {
	public static void main(String[] args) {
		String name=null;
		try {
			System.out.println(name.length());
		}
		catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
	}


}
