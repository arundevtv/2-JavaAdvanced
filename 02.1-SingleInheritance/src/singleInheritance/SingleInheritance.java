package singleInheritance;
//----------------------------
class Parent{
	int number=10;
	String s="its parent class string";
	void display()
	{
		System.out.println(number);//10
		System.out.println(s);//its parent class string
	}	
}

//----------------------------------

class Child extends Parent{
	
	int number=100;
	String s="its child class string";
	void display()
	{
		System.out.println(number);//100
		System.out.println(s);//its child class string
	}
	
	void displayThisClass()
	{
		display();
		System.out.println(number);//100
	}
	
	void displaySuperClass()
	{
		super.display();/* ചൈൽഡ് ക്ലാസിലും പേരെന്റ് ക്ലാസിലും ഒരേ പേരുള്ള മെത്തേഡ് ഉണ്ടെങ്കിൽ 
		ചൈൽഡ് ക്ലാസിൽ നിന്നുകൊണ്ട് പാരന്റ് ക്ലാസിലെ മെത്തേഡ് ലഭിക്കണമെങ്കിൽ 
		സൂപ്പർ കീവേർഡ്  ഉപയോഗിക്കാം */
		System.out.println(super.number);
	}	
}

//----------------------------





public class SingleInheritance {
	
	public static void main(String[] args)
	{
		
		Parent obj1=new Parent();
		Child obj2=new Child();
		
		obj1.display();
//		obj2.display();	
		
		obj2.displayThisClass();
		obj2.displaySuperClass();
		
		//Obj2.super.display()  it is wrong.
		/* മെയിൻ ക്ലാസിൽ നിന്നുകൊണ്ട് സൂപ്പർ keyword ഉപയോഗിച്ച് പാരന്റ് ക്ലാസിലെ 
		 * മെത്തേഡുകളോ വേരിയബിളുകളോ വിളിക്കാൻ സാധിക്കില്ല */	
		
		
	}

}
