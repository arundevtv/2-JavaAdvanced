package arrayListPrograms;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListPrograms {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> list=new ArrayList<String>();
		list.add("arun");
		list.add("varun");
		list.add("Shan");
		list.add("arun");
		
		
		Iterator itr=list.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
