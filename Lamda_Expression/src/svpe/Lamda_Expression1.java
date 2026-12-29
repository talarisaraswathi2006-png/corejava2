package svpe;
interface Message{
	void display(String name);
}
public class Lamda_Expression1 {
	public static void main(String[] args) {
		Message m= name-> {
			System.out.println("Welcome to  " + name);
		};
		m.display("java");
	}

}
