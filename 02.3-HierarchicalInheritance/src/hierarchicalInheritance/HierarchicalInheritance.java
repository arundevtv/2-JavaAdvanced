package hierarchicalInheritance;

//-----------------------
class Parent{
	int number=1;
	void display()
	{
		System.out.println(number);
	}
	
}
//-----------------------

class ChildOne extends Parent{
int number=20;
	void display()
	{
		System.out.println(number);
		System.out.println(super.number);
	}	
}
//-----------------------
class ChildTwo extends Parent{
	int number=30;
	void display()
	{
		System.out.println(number);
		System.out.println(super.number);
	}
}
//-----------------------
public class HierarchicalInheritance {

	public static void main(String[] args) {
		
		ChildOne obj1=new ChildOne();
		obj1.display();
		
		
		ChildTwo obj2=new ChildTwo();
		obj2.display();
	}

}
