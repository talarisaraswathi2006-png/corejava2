package LinkedHashMap;
import java.util.*;
public class containts {
	public static void main (String[] args) {
		LinkedHashMap< Integer, String> map = new LinkedHashMap<>();
		map.put(1, "dog");
		map.put(2, "cat");
		map.put(3, "monkey");
		map.put(2, "cat");
		map.put(null, "donkey");
		map.put(4, null);
		
		System.out.println(map);
		System.out.println(map.containsKey(2));
		System.out.println(map.containsKey(1));
		System.out.println(map.containsValue("rabit"));
		System.out.println(map.containsKey(5));
		map.remove(2);
		System.out.println(map);
		System.out.println("size: "+map.size());
		map.remove(4);
		System.out.println(map);
		map.clear();
		System.out.println(map);
		for (Integer Key:map.keySet()) {
			System.out.println(Key + "" + map.get(Key));
		}
		
		
	}

}
