package interfaceExampl;

interface Animal{
//	int NumberOfLegs;  it is wrong you must initialize.
	int NumberOfLegs=4;
	abstract void sound();  //Methods inside the interface should be Abstract or public
	public void color();	//Methods inside the interface by default public and abstract.
	
}

class Dog implements Animal{
	
	public void sound() {
		System.out.println("Bow Bow");
	}
	public void color() {
		System.out.println("White");
	}
	
	
}




public class InterfaceExample {

	public static void main(String[] args) {
		Dog obj=new Dog();
		obj.sound();
		obj.color();
		System.out.println(obj.NumberOfLegs);

	}

}
