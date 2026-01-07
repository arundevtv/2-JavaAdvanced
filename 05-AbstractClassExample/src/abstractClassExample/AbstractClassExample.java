package abstractClassExample;
//----------------------------------------
abstract class Animal{
	
	abstract void sound();  //Abstract method-Every Abstract class should contain at least one Abstract method.
	//abstract method contains only method declaration no definition.
	void color() {  //Normal Method Abstract class may or may not be contain normal methods.
		System.out.println("Black");
	
	}
}
//----------------------------------------
class Dog extends Animal{
	void sound() {
		System.out.println("Bow Bow");
	}	
}
//----------------------------------------

class Cat extends Animal{
	void sound() {
		System.out.println("Meow Meow");
	}	
}
//----------------------------------------

public class AbstractClassExample {

	public static void main(String[] args) {
//		Animal obj=new Animal();   it is wrong we can't create object for abstract class.
		Dog obj=new Dog();
		obj.color();
		obj.sound();
		Cat obj1=new Cat();
		obj1.color();
		obj1.sound();

	}

}
