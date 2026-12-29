package Runtime;
class InvalidAgeException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	InvalidAgeException(String message){
		super(message);
	}
}
public class RunTime_Exception {
	static void checkAge(int age) {
		if(age<18) {
			throw new InvalidAgeException("Age must be 18 or above");
		}
		System.out.println("registration is complete");
	}
	public static void main(String[] args) {
		try {
			checkAge(19);
		}
		catch(InvalidAgeException e) {
			System.out.println(e.getMessage());
		}
	}

}
