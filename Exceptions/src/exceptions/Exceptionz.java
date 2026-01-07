package exceptions;

import java.io.IOException;

public class Exceptionz {
	
	  public static void divident(int a,int b)throws IOException // ee methodil oru exception varan chance und
	{
		if(b==0) {
			throw new ArithmeticException("Here Try to Divisible by zero===");
				}	
		System.out.println(a/b);		
	}
	
	
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
				
//Handling Exception with try catch.		
		
		try {
			int result2=10/0;
		}
		catch(ArithmeticException e) {
			System.out.println("Division By zero,try,catch");
			
		}

		System.out.println("--------------------------------------");
//Handling Exception with try catch. code go with out exception.		

		try {
			int result2=10/5;  //this is not exception so catch block will not work.
		}
		catch(ArithmeticException e) {   // this block will not work.
			System.out.println("Division By zero");
			
		}
		finally {			// this block always work.
			System.out.println("try and finally block executed,try,finally;catch not worked");
		}
		System.out.println("--------------------------------------");
//Handling Exception with try catch.code go with  exception.			

		try {
			int result3=10/0;  //this is exception so catch block will  work.
		}
		catch(ArithmeticException e) {   // this block will  work.
			System.out.println("Division By zero");
			
		}
		finally {			// this block always work.
			System.out.println("try,catch,finaly  is executed");
		}	
	
		

//Handling Exception with try catch.code go with  exception.	
divident(10,2);		


//Handling Exception with try catch.code go with  exception.	
divident(10,0);   // it show exception in red color code will not run after this.


		
	
		System.out.println("--------------------------------------");
//With out Handling Exception with try catch.Show Exception in console codes after this will not excecute.		
		int result1=10/0;
		
	}

}
