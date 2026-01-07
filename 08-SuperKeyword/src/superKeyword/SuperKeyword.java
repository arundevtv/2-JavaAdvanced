package superKeyword;
//---------------------------------------------

class Parent{
	
	String Word="Parent String";
	
	Parent()
	{
		System.out.println("Parent class without argument constructor:");
	}
	
	Parent(String s){
		System.out.println("Parent class with argument constructor:"+s);
	}

	
	void display()
	{
		System.out.println("Parent Method");
	}
	
}
//---------------------------------------------

class Child extends Parent{
	
	String Word="Child String";
	
	Child(){
		System.out.println("Child class without argument constructor:");
		
	}
	Child(String word){
		super(word);
		System.out.println("Child class with argument constructor:"+word);
		
	}

		
	void display() 
	{
		System.out.println("Child Method");
		 
	}
	
	void Output() {
		
		display();//Accessing the Method "display" in the Child class
		super.display();//Accessing the Method "display" in the Parent class
		
		System.out.println(Word);//Accessing the variable "word" in the Child class
		System.out.println(super.Word); //Accessing the variable "word" in the parent class
		
	}
	//---------------------------------------------	
	
	
	
}

public class SuperKeyword {

	public static void main(String[] args) {
		
		Child obj=new Child("hai");	
		obj.Output();
		
/*		obj.super.display()    ഇങ്ങനെ മെയിൻ ക്ലാസ്സിൽ നിന്നുകൊണ്ട് സൂപ്പർ Keyword  
 * ഉപയോഗിച്ച് പാരന്റ് ക്ലാസിലെ മെത്തേഡിനെയോ വേരിയബിളിനെയോ വിളിക്കാൻ സാധിക്കില്ല */

	}

}
