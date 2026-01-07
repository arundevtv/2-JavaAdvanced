package constructorWithSuper;

/*ചൈൽഡ് ക്ലാസിന് ഒബ്ജക്റ്റ് ക്രിയേറ്റ് ചെയ്യുമ്പോൾ എപ്പോഴും വർക്ക് ആവുന്നത് പാരന്റ് ക്ലാസിലെ വിത്തൗട്ട് ആർഗ്മെന്റ്  കൺസ്ട്രക്ടർ 
 * ആണ്. എന്നാൽ പാരന്റ് ക്ലാസിലെ വിത്ത് ആർഗ്മെന്റ് കൺസ്ട്രക്ടർ വർക്ക് ചെയ്യണമെങ്കിൽ SUPER കീവേഡ് ഉപയോഗിക്കണം.
 */
//---------------------------------------------
class Parent{
 	Parent(){
		System.out.println("Parent Without Argument");
	}
	Parent(String word){
		System.out.println("Parent With Argument:"+word);
	}
}
//---------------------------------------------
class Child extends Parent{
	 Child(){
			System.out.println("Child Without Argument");
		}
	 Child(String word){
		 
		 super(word); //Super should be used in first line inside the constructor.
		 
			System.out.println("Child With Argument:"+word);
		}
}
//---------------------------------------------
public class ConstructorWithSuper {
	
	public static void main(String[] args) {
		
		Child obj=new Child("Hai..");
		
/*ചൈൽഡ് ക്ലാസിനു ഒബ്ജക്റ്റ് create ചെയ്ത് അതിലൂടെ arguments പാസ്സ് ചെയ്തു.ഇവിടെ ആദ്യം വർക്ക് ചെയ്യുക പാരന്റ് ക്ലാസിന്റെ 
* വിത്ത്  ആർഗ്മെൻറ് കൺസ്ട്രക്ടർ ആയിരിക്കും.അതിനു ശേഷം ചൈൽഡ് ക്ലാസിന്റെ വിത്ത് ആർഗ്മെന്റ് കൺസ്ട്രക്ടർ വർക്ക് ചെയ്യും. 
* പാരന്റ് ക്ലാസിന്റെ വിത്തൗട്ട് ആർഗ്മെന്റ് കൺസ്ട്രക്ടർ ഉം ചൈൽഡ് ക്ലാസ്സിന്റെ വിത്തൗട്ട് ആർഗ്മെൻറ് കൺസ്ട്രക്ടർ ഉം വർക്ക് ചെയ്യത്തേയില്ല.
*/


	}

}

/*o/p
Parent With Argument:Hai..
Child With Argument
*/
