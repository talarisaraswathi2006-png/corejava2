package Custom;
class InsufficientBalanceException extends Exception{
	InsufficientBalanceException(String message){
		super(message);
	}
}
public class Custom_Exception {
	static void withdraw(int balance,int amount) throws InsufficientBalanceException{
		if (amount>balance) {
			throw  new InsufficientBalanceException(
					"Insufficient Balance");
			}
		System.out.println("withdraw complete");
		}
	public static void main(String[] args) {
		int balance =10000000;
		try {
			withdraw(balance,5000);
		}
		catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		}
	}

}
