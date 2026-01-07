package staticKeyword_Block;

public class StaticBlock {
	 String nonstatvar="Iam not a ststic variable";
	 static String staatVar="Iam a ststic variable";
	 static  public void  staticDisplay() {
		System.out.println("iam a static method");
	}
	 
	 public void nonstaticDisplay() {
		System.out.println("iam a non static method");
	}
	
	static {
		System.out.println("iam static block.i will work first");
//സ്റ്റാറ്റിക് ബ്ലോക്കുകളിൽ നോൺ സ്റ്റാറ്റിക് വേരിയബിളുകളും മെത്തേഡുകളും വർക്ക് ചെയ്യില്ല
//		System.out.println(nonstatvar); 
//		nonstaticDisplay();
		
		
//സ്റ്റാറ്റിക് ബ്ലോക്കിനുള്ളിൽ സ്റ്റാറ്റിക് വേരിയബിളുകളും സ്റ്റാറ്റിക് മേത്തടുകളും  മാത്രമേ  ഉപയോഗിക്കാൻ സാധിക്കു	.	
		System.out.println(staatVar);
		staticDisplay();
		
		}

	public static void main(String[] args) {
		System.out.println("iam main method,will work after static block");

	}

}
