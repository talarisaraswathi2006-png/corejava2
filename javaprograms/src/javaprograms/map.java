//map
package javaprograms;
import java.util.*;

public class map {
	public static void main(String[] args) {
		Map<Integer,String>s=new HashMap<>();
		s.put(101, "radha");
		s.put(102, "krishnan");
		s.put(103, "vinayaka");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("  shivan"));
		System.out.println(s.size());
		System.out.println(s);
	}

}
