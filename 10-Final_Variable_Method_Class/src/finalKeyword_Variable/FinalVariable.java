package finalKeyword_Variable;


class Parent{
	
	final double PI=3.14;
	
//	void changePI(double PI){     This will not work becouse final variable canot change.
//		this.PI=PI;
//	}
	
}


public class FinalVariable {

	public static void main(String[] args) {
		Parent obj=new Parent();
		System.out.println(obj.PI);
		
//		obj.changePI(4.14);  This will not work becouse final variable canot change.

	}

}
