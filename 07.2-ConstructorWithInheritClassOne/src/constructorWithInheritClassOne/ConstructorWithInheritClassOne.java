package constructorWithInheritClassOne;

class Parent{
	Parent(){  //Parent class have a without argument constructor.
		System.out.println("parent without constructor");
	}
}

class Child extends Parent{
	Child(){	//Child class have a without argument constructor.
		System.out.println("Child without constructor");
	}
}

public class ConstructorWithInheritClassOne {

	public static void main(String[] args) {
		Child obj=new Child();
		
/*ഒബ്ജക്റ്റ് ക്രിയേറ്റ് ചെയ്തത് ചൈൽഡ് ക്ലാസിന് ആണെങ്കിലും ആദ്യം വർക്ക് ചെയ്യുക പാരന്റ് ക്ലാസിന്റെ 
 * വിത്തൗട്ട് ആർഗ്മെൻറ് കൺസ്ട്രക്ടർ ആയിരിക്കും.അതിനു ശേഷം ചൈൽഡ് ക്ലാസിന്റെ 
 * വിത്തൗട്ട് ആർഗമെന്റ് കൺസ്ട്രക്ടർ വർക്ക് ചെയ്യും
 */
	}

}


/*o/p
parent without constructor
Child without constructor
*/