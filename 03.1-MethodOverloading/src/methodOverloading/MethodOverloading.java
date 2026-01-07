package methodOverloading;

class Polymorphism{
	
	
	int number=100;
	String str="TestString";
	//------------------------------------------------------------
	void display()//without argument
	{
		System.out.println("without arguement and no return type");
	}
	//------------------------------------------------------------
	void display(int n)
	{
		System.out.println("with int arguement and no return type:"+n);
	}
	//------------------------------------------------------------
	void display(String s) //Type of argument is different
	{
		System.out.println("with string arguement and no return type:"+s);
	}
	//------------------------------------------------------------
	int display(int k,int l)//Number of argument is different with return type.(return type not effects)
	{
	return k+l;
	}
	
	//------------------------------------------------------------
	
	void display(String s,int x) //Sequence of argument is different
	{
		System.out.println("with string and int arguement and no return type="+x+":"+s);
	}
	//------------------------------------------------------------
	
	void display(int x,String s) //Sequence of argument is different
	{
		System.out.println("with int and String arguement and no return type="+s+":"+x);
	}
		
	//------------------------------------------------------------

	
}

public class MethodOverloading {

	public static void main(String[] args) {
		
		
	Polymorphism obj1=new Polymorphism();
	obj1.display();
	obj1.display(2);
	obj1.display("Test");
	System.out.println(obj1.display(2, 6));
	obj1.display(2, "Test");
	obj1.display("Test", 2);
	
	
	

	}

}
