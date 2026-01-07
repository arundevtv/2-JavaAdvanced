package arrayDequePrograms;

import java.util.ArrayDeque;

public class ArrayDequeTwo {

	public static void main(String[] args) {
		
		ArrayDeque<String> Name=new ArrayDeque<>(); // FIFO
		Name.push("Ankit");
		Name.push("Ankush");
		Name.push("Altaf");
		System.out.println(Name);
		Name.pop();  //First add cheythathu adyam out aakum.(FIFO)
		System.out.print(Name);

	}

}
