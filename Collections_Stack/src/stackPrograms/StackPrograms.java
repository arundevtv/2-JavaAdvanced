package stackPrograms;

import java.util.Iterator;
import java.util.Stack;

public class StackPrograms {

	public static void main(String[] args) {
		
		Stack<String> list=new Stack<String>(); //LIFO
		
		list.add("Sarun");
		list.push("Svarun");
		list.add("SShan");
		list.add("Sarun");
		Iterator itr=list.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
			

	}
	}
}
