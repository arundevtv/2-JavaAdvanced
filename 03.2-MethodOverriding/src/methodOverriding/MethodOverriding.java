package methodOverriding;
 
class Parent{
	void display()
	{
		System.out.println("iam parent class method");	
	}
}
class Child extends Parent{
	void display()
	{
		System.out.println("iam child class method");
		
	}		
}


public class MethodOverriding {

	public static void main(String[] args) {
		
		Child obj1=new Child();
		obj1.display();
/*മെയിൻ ക്ലാസ്സിൽ നിന്നുകൊണ്ട് ചൈൽഡ് ക്ലാസിന് ഒബ്ജക്റ്റ് ക്രിയേറ്റ് ചെയ്യുന്നു. ആ ഒബ്ജക്ട് ഉപയോഗിച്ച് ചൈൽഡ് ക്ലാസിലും 
 * പാരന്റ് ക്ലാസിലും ഒരേ പേരിൽ ഉള്ള ഒരു മെത്തേഡ്(display) വിളിക്കുകയാണെങ്കിൽ, ചൈൽഡ് ക്ലാസ്സിൽ ഉള്ള മെത്തേഡ് 
 * ആയിരിക്കും വർക്ക് ചെയ്യുക. പേരന്റ് ക്ലാസ്സിൽ ഉള്ള  മെത്തേഡിനെ  മറച്ചുവയ്ക്കുന്നു. ഇതാണ് മെത്തേഡ് ഓവർ റൈഡിങ്.*/

	}

}
