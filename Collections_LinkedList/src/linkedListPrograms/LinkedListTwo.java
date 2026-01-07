package linkedListPrograms;

import java.util.LinkedList;

public class LinkedListTwo {

	public static void main(String[] args) {
		
		LinkedList<String> ls=new LinkedList<String>();
		ls.add("LSalman");
		ls.add("LMohamed");
		ls.add(1, "LOmana");
		System.out.println("Omana added to 1th position:-"+ls);//Omana added to 1th position
		ls.addFirst("Lfirst");
		System.out.println("LFirst added to first position:-"+ls);//LFirst added to first position
		ls.addLast("LiamLast");//if we want to add last this is recomending.
		System.out.println("LiamLast added to Last position:-"+ls);//LiamLast added to Last position
		ls.add("iam also Last");
		System.out.println("Normal add is also last:-"+ls);
		ls.add("LSalman");
		System.out.println("Duplicate is allowed:-"+ls);
		ls.add(2, "ThirdName");
		System.out.println("ThirdName added to third:-"+ls);
		ls.remove();
		System.out.println("remove begening element:-"+ls);
		//ls.removeFirst();
		//ls.removeLast();
		//ls.remove("ThirdName");


	}

}
