package LinkedHashMap;

import java.util.LinkedHashMap;

public class linked {
	public static void main(String[] args) {
		
		LinkedHashMap<Integer, String> students = new LinkedHashMap<>();
		
		students.put(1000, "Bhavya");
		students.put(1001, "thoyajakshi");
		students.put(1002, "saraswathi");
		
		Object[] key = students.keySet().toArray();
		
		for (Object k : key) {
			System.out.println(k);
			
		}
		
		
		
		
		
		}

}
