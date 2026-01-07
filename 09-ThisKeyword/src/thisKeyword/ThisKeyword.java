package thisKeyword;


class TestClass{
	
	String word;
	
	TestClass(){
		System.out.println("Constructor without argument work");
		
	}
	TestClass(int num){
		this();
		System.out.println("Constructor with argument work::"+num);
		
	}
	
	 void display() {
		System.out.println("Printing::::"+word);
	}
	
	
	void Setvalue(String word)
	{
		this.word=word;
		this.display();	
	}

}

public class ThisKeyword {
	

	public static void main(String[] args) {
		
		TestClass obj=new TestClass(8);
		obj.Setvalue("Test");


	}

}
