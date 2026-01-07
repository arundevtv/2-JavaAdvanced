package constructorWithAndWithOutArg;

//---------------------------------------------------------

class WithoutArgumentConstructor{
//This class have with out argument constructor
	WithoutArgumentConstructor()  		//constructor have same name as class name.
	{
		System.out.println("class-1 iam without argument constructor ");
	}
}
	
//---------------------------------------------------------

class WithArgumentConstructor{	
//This class have with argument constructor.
		
	WithArgumentConstructor(String word)
	{
		System.out.println(word+" class-2 iam with argument");
	}			
}	
//---------------------------------------------------------	

class WithAndWithotArgConstructor{	
//This class have with argument constructor	and without argument constructor.
	
	WithAndWithotArgConstructor()
	{
		System.out.println("class-3 iam without argument");
	}	
		
	WithAndWithotArgConstructor(String word)
		{
			System.out.println(word+" class-3 iam with argument");
		}				
	}
		
//---------------------------------------------------------	
	

public class ConstructorWithAndWithOutArg {

	public static void main(String[] args) {
		
	WithoutArgumentConstructor obj= new WithoutArgumentConstructor();
		
	WithArgumentConstructor obj1= new WithArgumentConstructor("Hai...");
		
	WithAndWithotArgConstructor obj2=new WithAndWithotArgConstructor();

	WithAndWithotArgConstructor obj3=new WithAndWithotArgConstructor("Hai...");
					
/*ഒരു ക്ലാസിന് ഒരു ഒബ്ജക്റ്റ് ക്രിയേറ്റ് ചെയ്യുമ്പോൾ തന്നെ ആ ക്ലാസിലെ കൺസ്ട്രക്ടർ വർക്ക് ചെയ്യുന്നു
 * ഒരു ക്ലാസ്സിൽ തന്നെ വിത്ത് ആർഗ്മെന്റ് കൺസ്ട്രക്ടറും വിത്തൗട്ട് ആർഗ്മെൻറ് കൺസ്ട്രക്ടറും ഉണ്ടാകാം
 * ക്ലാസിന് ഒബ്ജക്റ്റ് ക്രിയേറ്റ് ചെയ്യുമ്പോൾ ആർഗ്യുമെന്റ് പാസ് ചെയ്താൽ വിത്ത് ആർഗ്മെന്റ് കൺസ്ട്രക്ടർ വർക്ക് ചെയ്യുന്നു. 
 * ആർഗ്മെന്റ് പാസ് ചെയ്തില്ലെങ്കിൽ വിത്തൗട്ട് ആർഗ്മെൻറ് കൺസ്ട്രക്ടർ വർക്ക് ചെയ്യുന്നു.
 * */	
	}

}
