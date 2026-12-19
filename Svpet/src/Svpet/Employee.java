package Svpet;

public class Employee {
	String name;
	int age;
	Employee(String name,int age) {
		this.name=name;
		this.age=age;
	}
	void display() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
	}
	public static void main(String[] args) {
		Employee b=new Employee("radha", 20);
		b.display();
		Employee b1=new Employee("krishna", 21);
		b1.display();
		
	}

}
