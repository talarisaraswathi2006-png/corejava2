//abstraction
package javaprograms;
abstract class animals1{
	abstract void sound();
	void eat() {
		System.out.println("animal is eating");
	}
}
class Dog extends animals1{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
	
}
class cat extends animals1{
	@Override
	void sound() {
		System.out.println("cat meows");
	}
}


public class Demo1 {
	public static void main(String[] args) {
		Dog a=new Dog();
		a.eat()
	;
		cat c=new cat();
		c.eat();
	}

}
