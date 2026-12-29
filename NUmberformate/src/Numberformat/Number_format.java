package Numberformat;

public class Number_format {
	public static void main(String[] args) {
		String value="ABC";
		try {
			int number=Integer.parseInt(value);
			System.out.println(number);
		}
		catch(NumberFormatException e) {
			System.out.println("Invalid number formate");
			System.out.println(e.getMessage());
		}
	}

}
