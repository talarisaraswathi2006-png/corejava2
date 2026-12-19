package information;

public class Student {
	private String name;
	private int age;
	Student(String name,int age){
		this.name=name;
		this.age=age;
	}
	String getNAme() {
		return name;
	}
	int getAge() {
		return age;
	}
	public class Demo1{
		public static void main(String[] args) {
			Student s=new Student("saraswathi",20);
			int f=s.getAge();
			int a=s.getAge();
			System.out.println(f);
			System.out.println(a);
		}
	}

}
