package staticKeyword_Method;

class Calculate{
	  int number=10;
	  
	 void show() {
		  System.out.println("iam a normal method");
}
	 	  
	  static void display() {  //here we create a static method.
		 System.out.println("Static method"); 
//		 System.out.println(number);  //it will not work 
		 
/*number എന്നത് ഒരു നോൺസ്റ്റാറ്റിക് വേരിയബിൾ ആണ് സ്റ്റാറ്റിക് Mehod നുള്ളിൽ ഒരു നോൺ സ്റ്റാറ്റിക് വേരിയബിളിന് 
 * ഉപയോഗിക്കാൻ സാധിക്കില്ല. number ഒരു സ്റ്റാറ്റിക് ടൈപ്പ് വേരിയബിൾ ആണ് എങ്കിൽ ഇത് വർക്ക് ചെയ്യും		 
 */
		 
//		 show();   //it will not work

 /*show എന്നത് ഒരു നോൺസ്റ്റാറ്റിക് Mehod ആണ് സ്റ്റാറ്റിക് Mehod നുള്ളിൽ ഒരു നോൺ സ്റ്റാറ്റിക് Mehod 
  * ഉപയോഗിക്കാൻ സാധിക്കില്ല. show ഒരു സ്റ്റാറ്റിക് ടൈപ്പ് Mehod ആണ് എങ്കിൽ ഇത് വർക്ക് ചെയ്യും.		 
  */
	  }
}

public class StaticMethod {

	public static void main(String[] args) {

		System.out.println("Static method we can call with class name with out creating Object toa a class");
	
		Calculate.display();  //we can call static method with out creating object.
/*ഒരു സ്റ്റാറ്റിക് മെത്തേഡിനെ കോൾ ചെയ്യാൻ ആ മെത്തേഡ് ഉള്ള ക്ലാസിന് ഒബ്ജക്റ്റ് ക്രിയേറ്റ് ചെയ്യേണ്ട ആവശ്യമില്ല
*  പകരം ആ className.സ്റ്റാറ്റിക് മെത്തേഡ് വിളിച്ച് കോൾ ചെയ്യാം.
*/

		
	}

}
