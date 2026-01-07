package hashMap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//https://www.javaguides.net/2023/07/hashmap-vs-hashtable-difference-between.html
		HashMap<Integer, String> hamap1 = new HashMap<>();
		hamap1.put(1, "Value1");
		hamap1.put(2, "Value2");
		hamap1.put(null, "Value3");  // This is fine 
		hamap1.put(4, null);  // This is fine 
		hamap1.put(5, null);  // This is fine 
		hamap1.put(null, "Value");  // This is fine 
		
		System.out.println(hamap1);
		
		
		for(Map.Entry<Integer, String> hp1:hamap1.entrySet()) {
		System.out.println(hp1.getKey()+ "=" + hp1.getValue());
		}
		

		
	
	}

}
