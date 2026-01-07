package customExceptionz;

public class Account {
	
	static void withdraw(int amount)throws InsufficientAmountExceptionz
	{
		if(amount>1000) {
			throw new InsufficientAmountExceptionz("You dont have sufficient amount");
		}
		else
		{
			System.out.println("You can successfully withdraw amount");
		}	
	}

	public static void main(String[] args) {
		
		try {
			
			
			withdraw(500); //will  throw exception.
		//	withdraw(2000);   // will not throw exception
		}
		catch(Exception e){
			e.printStackTrace();
			
		}
		
		
	}

}
