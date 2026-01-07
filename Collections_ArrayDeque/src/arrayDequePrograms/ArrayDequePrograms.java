package arrayDequePrograms;

import java.util.ArrayDeque;

public class ArrayDequePrograms {

	public static void main(String[] args) {
		
		ArrayDeque<String> ad=new ArrayDeque<String>();
		ad.push("salim");
		ad.add("Dhamu");
		ad.addFirst("Aadya");
		ad.addLast("Avasan");
		
		for(String st:ad) {
			
			System.out.println(st);
			
		}

	}

}
