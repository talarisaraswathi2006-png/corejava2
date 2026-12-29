package javaprograms;

interface Animal2{
	void sound();
	void eat();
	
}
class Dog1 implements Animal2{
	public void sound() {
		System.out.println("dog barks");
		
	}
	public void eaat() {
		System.out.println("dog eats biryani");
	}
	@Override
	public void eat() {
		
	}
}
public class Demo {
	public static void main(String[] arhs) {
		Dog1 d=new Dog1();
		d.sound();
		d.eat();
		}

}
