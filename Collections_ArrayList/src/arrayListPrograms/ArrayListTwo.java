package arrayListPrograms;

import java.util.ArrayList;

public class ArrayListTwo {

	public static void main(String[] args) {
		ArrayList<String> list=new ArrayList<String>();
		list.add("arun");
		list.add("varun");
		list.add("shan");
		list.add("arun");
		System.out.println(list);
		
		//add one element to second position after "arun" [[[[[[[[[[ADD]]]]]]]]]]
		list.add(1, "anu");
		System.out.println(" anu added to the first position [add(1, anu)]:_"+list);
		
		//remove first element[[[[[[[[[[REMOVE]]]]]]]]]]
		list.remove(0);
		System.out.println("removed 0th element [remove(0)]:-"+list);
		//remove any purticular elemt element "Shan"
		list.remove("shan");
		System.out.println("shan remove from list [remove(shan)]"+list);
		
		//replace any purticular index elemt.[[[[[[[[[[REPLACE]]]]]]]]]]
		list.set(2, "rema");
		System.out.println("2nd position Name rplace with rema  [set(2, rema)]" +list);
				
		System.out.println("Taking Valu using index from array list:"+list.get(0));//)th positionile alue edukan
				
		System.out.println(list);
		//Clear full arrray list.[[[[[[[[[[CLEAR]]]]]]]]]]
		list.clear();
		System.out.println("cleared all:-"+list);
	}

}
