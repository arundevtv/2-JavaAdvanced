package classobject;

//--------------

class Class1{
	
	String a="class one string";
	
}

//--------------

class Class2{
	
	String b="class two string";
	
}
//--------------


public class ClassObject {
	
	public static void main(String [] args)
	{
		
		Class1 obj1=new Class1();
		System.out.println(obj1.a);
		
		
		Class2 obj2=new Class2();
		System.out.println(obj2.b);
				
		
	}

}
