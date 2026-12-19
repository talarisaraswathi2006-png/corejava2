package parent;

public class child {
	int number=100;
	void display() {
		System.out.println("parent method");
	}

}
class Child extends Parent{
	int number=200;
	void show() {
		System.out.println("Child number: " + number);
		System.out.println("Parent number: " +suer number);
		super = display;
	}
	Public static void main(String[] args) {
		child c = new child();
		c.show();
		
	}
}

}
