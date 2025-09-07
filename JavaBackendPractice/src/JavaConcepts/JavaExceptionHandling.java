package JavaConcepts;

public class JavaExceptionHandling {

	public static void main(String[] args) {
		//ArithmeticException
		try {
			int division = 5/0;
			System.out.println(division);
		}
		catch(ArithmeticException e) {
			System.out.println("Number cannot divided by Zero: "+e.getMessage());
		}
		
		
		//NullPointerException
		
		try {
			String exception =null;
			
			int len=exception.length();
		}
		catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
		
		//ArrayIndexOutOfBoundException
		
		try {
			int arr[]=new int[5];
			
			int value = arr[10];
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		
		//NumberFormatException
		
		try {
			String value = "abc";
			int Conversion =Integer.parseInt(value);
			
			
		}
		catch(NumberFormatException e) {
			System.out.println(e.getMessage());
		}
		
		//IllegalArgumentExceptio
		try {
			CheckAge(-5);
		}
		catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		
		
	}	
		
	public static void CheckAge(int age) {
		if(age<0) {
			throw new IllegalArgumentException("Age cannot be Negative!!");
		}
	}
}
