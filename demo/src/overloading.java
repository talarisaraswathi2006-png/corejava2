// method overloading
public class overloading {
	static void dog() {
		System.out.println("bark");
	}
	static void dog(int a,int b) {
		System.out.println("eating");
	}
	static void dog(int d,float c) {
		System.out.println("playing");
		
	}
	public static void main(String[] args) {
		dog();
		dog(10,20);
		dog(10,20f);
	}

}
