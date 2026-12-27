import java.util.*;

public class Main {
	
	public static void main(String[] args) {
		hashDemo();
		
	}
	
	public static void hashDemo() {
		String name = "Shyam";
		Integer num = 121234;
		
		//int code = name.hashCode();
		int code = num.hashCode();
		
		//System.out.println(code);
		
		//HashMap
		HashMap<String, Integer> map = new HashMap<>();
		map.put("Shyam", 89);
		map.put("Roushan", 99);
		map.put("Vaibhav", 94);
		map.put("Shashi", 89);
		map.put("Aman", 95);
		
		System.out.println(map);
		//System.out.println(map.get("Shashi"));
		//System.out.println(map.getOrDefault("Ayan", 77));
		//System.out.println(map.containsKey("Roushan"));
		
		//HashSet
		HashSet<Integer> set = new HashSet<>();
		set.add(91);
		set.add(91);
		set.add(12);
		set.add(23);
		set.add(12);
		
		System.out.println(set); // output : 91, 23, 12 (dublicates are not allowed in set).
	}
	
}
