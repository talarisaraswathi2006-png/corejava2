package svpe;
import java.util.*;
public class Practice_Arraylist {

	    public static void main(String[] args) {
	        ArrayList<String> a = new ArrayList<>();
	        System.out.println("Student Names:");
	        a.add("Ravi");
	        a.add("Kiran");
	        a.add("Rahul");
	        a.add("Suresh");
	        a.add(2, "Arun");
	        a.forEach(b -> System.out.println(b));
	        System.out.println("Total Students: " + a.size());
	    }
}

