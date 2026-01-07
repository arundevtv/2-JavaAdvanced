package multilevelInheritance;
//-----------------------
class GrandParent{
	int number=1;
	void display()
	{
		System.out.println(number);
	}
	
}
//-----------------------
class Parent extends GrandParent{
	int number=10;
	
	void display()
	{
		System.out.println(number);
		super.display();
	}
}
//-----------------------
class Child extends Parent{
	int number=100;
	
	void display()
	{
		System.out.println(number);
		super.display();
	}
	
}
//-----------------------




public class MultilevelInheritance {

	public static void main(String[] args) {
		
		Child obj3=new Child();
		obj3.display();

	}

}
