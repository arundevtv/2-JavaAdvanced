package staticKeyword_Variable;

class counter1{
	
	int counter=0; //here variable declare as a non Static.(Normal variable)
	void incrimentAndDisplay() {
		counter++;
		System.out.println(counter);
	}
}

class counter2{
	
	static int counter=0; //here variable declare as a Static.
	void incrimentAndDisplay() {
		counter++;
		System.out.println(counter);
	}
}



public class StaticVariable {

	public static void main(String[] args) {
		
			counter1 obj1=new counter1();
			obj1.incrimentAndDisplay();
			
			counter1 obj2=new counter1();
			obj2.incrimentAndDisplay();
			
	System.out.println("--------------");		
			
			counter2 obj3=new counter2();
			obj3.incrimentAndDisplay();
			
			counter2 obj4=new counter2();
			obj4.incrimentAndDisplay();
	System.out.println("--------------");	
	
			System.out.println("Static variable we can call with class name= "+counter2.counter);
			
/*എല്ലാ ക്ലാസ് ഇൻസ്റ്റൻസ് കൾക്കും പൊതുവായുള്ളവയാണ് സ്റ്റാറ്റിക് വേരിയബിളുകൾ.(അതായത് ഒരു ക്ലാസിനു 
create ചെയ്യുന്ന ഓരോ object കൾക്കും ആ ക്ലാസ്സിലെ സ്റ്റാറ്റിക് വാരിയൽ കോമൺ ആയിരിക്കും.)സ്റ്റാറ്റിക് വേരിയബിളിൻ്റെ 
ഒരൊറ്റ പകർപ്പ് മാത്രമേ ഉണ്ടാകുകയുള്ളൂ അതാണ്  എല്ലാ ക്ലാസ് ഇൻസ്റ്റൻസ് കളിലും  പങ്കിടുന്നത് .
ഇത് ഒരു ക്ലാസ്-ലെവൽ വേരിയബിളായതിനാൽ, ക്ലാസ് മെമ്മറിയിൽ ലോഡ് ചെയ്യുമ്പോൾ അത്തരം വേരിയബിളുകളുടെ 
മെമ്മറി അലോക്കേഷൻ ഒരിക്കൽ മാത്രമേ സംഭവിക്കൂ.ഒരു ഒബ്‌ജക്റ്റ് ഒരു സ്റ്റാറ്റിക് വേരിയബിളിൻ്റെ വാല്യൂ മാറ്റിയാൽ ,
ആ മാറ്റം എല്ലാ ഒബ്‌ജക്റ്റുകളിലും പ്രതിഫലിക്കുന്നു.	*/		

	}

}
