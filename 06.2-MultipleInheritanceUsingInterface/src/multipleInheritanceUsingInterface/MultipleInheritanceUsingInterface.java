package multipleInheritanceUsingInterface;
//------------------------------------------------
//Parent Interface -1
interface ParentOne{
	int num=10;
//	int number;  with out value we canot give.
	public void display();//Both Interface contains a display method

}

//-------------------------------------------------
//Parent Interface -2
interface ParentTwo{
	int num=20;
	
	public void display();//Both Interface contains a display method
}

//-------------------------------------------------
//Implements the interfaces in a class.

class CommonChildClass implements ParentOne,ParentTwo{
	int number=5;
	public void display(){
		System.out.println("This display method is for Parent one and parent two");
	}
}

//-------------------------------------------------

public class MultipleInheritanceUsingInterface {

	public static void main(String[] args) {
		CommonChildClass obj=new CommonChildClass();
		obj.display();

		
//		System.out.println(obj.num); //This code will not work it show error "The field obj.num is ambiguous"
//Becouse variable num is present in both 	ParentOne and ParentTwo	
		

	}

}
