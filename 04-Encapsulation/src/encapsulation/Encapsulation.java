package encapsulation;


class Employee{
	
	private String Name;  //Here Variables Name&Age are private for data security.
	private int Age;
	
	
	public String getName() //for getting that private variables outside the class 
	{						//Here using public getName&getAge methods. 
		return Name;
	}
	public int getAge()
	{
		return Age;
	}
	
	public void setName(String Name)
	{
		this.Name=Name;
		
	}
	public void setAge(int Age)
	{
		this.Age=Age;
	}
	
	
}


public class Encapsulation {

	public static void main(String[] args) {
		
		Employee obj=new Employee();
		obj.setName("TestName");
		obj.setAge(25);
		System.out.println(obj.getName());
		System.out.println(obj.getAge());
		
//		System.out.println(obj.Name);  // it is wrong,can't take data like this.
//		System.out.println(obj.Age);
/*പ്രൈവറ്റ് ആയി നൽകിയ വേരിയബിളിൽ ആണ് ഡാറ്റ വെച്ചിരിക്കുന്നത് ആ വേരിയബിളുകൾ മറ്റൊരു ക്ലാസിൽ 
 * നിന്നുകൊണ്ട് അക്സസ്സ്  ചെയ്യാൻ സാധിക്കില്ല.അതിനാൽ ഇവിടെ ഡാറ്റക്ക്  സെക്യൂരിറ്റി ലഭിക്കുന്നു.*/
	}

}



