package stackPrograms;

import java.util.Stack;

public class StackTwo {

	public static void main(String[] args) {
		
		Stack<String> st=new Stack<String>();
		
		st.add("Madhu");
		st.push("Sajith");
		st.push("Rahul");
		st.push("Shoni");
		st.push("Tony");
		
		System.out.println(st); //LIFO (last In First Out)
		
		st.pop();  //if we pop last added/pushed name will POP(remove)
		System.out.println(st);
		
		

	}

}
