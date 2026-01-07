package staticKeyword_Nestedclass;

class MainClass{
	
	class InnerClass{
		void display() {
			System.out.println("iam inner class");
		}
	}
	
	static class InnerStaticClass{
		void display() {
			System.out.println("iam inner static class");
		}
	}
}

public class StaticNestedClass {

	public static void main(String[] args) {
		MainClass obj= new MainClass();
		
		MainClass.InnerClass obj1=obj.new InnerClass();
		obj1.display();
		MainClass.InnerStaticClass obj2=new MainClass.InnerStaticClass(); 
		obj2.display();

	}

}
