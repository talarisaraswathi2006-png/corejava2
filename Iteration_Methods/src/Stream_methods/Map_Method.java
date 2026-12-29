package Stream_methods;
import java.util.*;
public class Map_Method {
	public static void main (String[] args) {
		List<String> names=Arrays.asList("java","python","spring");
		names.stream()
		.map(String::toUpperCase)
		.forEach(System.out::println);
	}
	

}
