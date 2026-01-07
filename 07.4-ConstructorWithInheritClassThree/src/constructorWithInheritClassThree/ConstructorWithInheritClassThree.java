package constructorWithInheritClassThree;

 class Parent{
	 Parent(){
		 System.out.println("Parent Without Argument"); 
	 }
	 Parent(String word){
		 System.out.println("Parent With Argument");
	 }
 }

 class Child extends Parent{
	 Child(){
		 System.out.println("Child Without Argument"); 
	 }
	 Child(String word){
		 System.out.println("Child With Argument");
	 }
 }
public class ConstructorWithInheritClassThree {

	public static void main(String[] args) {
		
		Child obj= new Child();
/*ഒബ്ജക്റ്റ് ക്രിയേറ്റ് ചെയ്തത് ചൈൽഡ് ക്ലാസിന് ആണെങ്കിലും ആദ്യം വർക്ക് ചെയ്യുക പാരന്റ് ക്ലാസിന്റെ 
* വിത്തൗട്ട് ആർഗ്മെൻറ് കൺസ്ട്രക്ടർ ആയിരിക്കും.അതിനു ശേഷം ചൈൽഡ് ക്ലാസിന്റെ 
* വിത്തൗട്ട് ആർഗമെന്റ് കൺസ്ട്രക്ടർ വർക്ക് ചെയ്യും.പാരന്റ് ക്ലാസ്സിന്റെയും ചൈൽഡ് ക്ലാസിന്റെയും വിത്ത് ആർഗ്മെന്റ് 
* കൺസ്ട്രക്ടർ വർക്ക് ചെയ്യത്തേയില്ല.
*/
	}

}
