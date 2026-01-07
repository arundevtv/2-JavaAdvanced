package finalKeyword_Method;
//----------------------------------------


class Parent{
	final void display() {  //Declared as final method.
		System.out.println("Parent class final Method without Argument");
	}
	
	final void display(int a) {  //Declared as final method with argument.Method over loading is possible.
		System.out.println("Parent class final Method with Argument:"+a);
	}
}
//----------------------------------------


class Child extends Parent {
//	void display() {      //We can't write like this.becouse Final methods can't over ride.
//		System.out.println("Child class  Method");
//	}
}

//----------------------------------------



public class FinalMethod {

	public static void main(String[] args) {
		
		Parent obj=new Parent();
		obj.display();  // Direct calling Final method.
		
		Child obj1=new Child();  
		obj1.display();		//We can Inherit final Method. 
		obj1.display(5);		//We can Inherit final Method. 
		
//ഫൈനൽ മെത്തേഡുകളെ നമ്മൾക്ക് ഇൻഹറിറ്റ് ചെയ്യാൻ സാധിക്കും എന്നാൽ ഓവറൈഡ് ചെയ്യാൻ സാധിക്കില്ല		

	}

}
