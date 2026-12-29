package exeptional_handling;

public class Exceptinal_handling_Keyword {
	public static void main(String[] args) {
		try {
			int a=10/0;
			System.out.println(a);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Code Complete");
		}
	} 

}
