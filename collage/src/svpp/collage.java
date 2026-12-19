package svpp;

public class collage {
	String name;
	String age;
	collage(String name, String age) {
		this.name=name;
		this.age=age;
	}
	void display() {

		System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }

    public static void main(String[] args) {

        collage c1 = new collage("Saraswathi", "20");

        c1.display();
	}
	
	

}
