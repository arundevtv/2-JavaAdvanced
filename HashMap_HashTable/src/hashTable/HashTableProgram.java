package hashTable;

import java.util.Hashtable;
import java.util.Map;
import java.util.Map.Entry;

public class HashTableProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hashtable<Integer, String> hashtable1 = new Hashtable<>();
		hashtable1.put(1, "Value1");
		hashtable1.put(2, "Value2");
		System.out.println(hashtable1);
		
		for(Entry<Integer,String> ht1:hashtable1.entrySet()) {
			System.out.println(ht1.getKey()+" = "+ht1.getValue());
		}

	}

}
