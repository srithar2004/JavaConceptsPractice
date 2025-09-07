package JavaConcepts;

class AgeExceptionHandling extends Exception{
	public AgeExceptionHandling(String Message) {
		// TODO Auto-generated constructor stub
		super(Message);
	}
}

class EligibleAge{
	private int eligibleAge;
	
	public EligibleAge(int eligibleAge) {
		// TODO Auto-generated constructor stub
		this.eligibleAge=eligibleAge;
	}
	
	public void CheckAge(int InputAge) throws AgeExceptionHandling{
		if(InputAge<eligibleAge) {
			throw new AgeExceptionHandling("Candidate Not Eligible to Vote!!");
		}
		else {
			System.out.println("Candidate eligible to Vote!!");
		}
	}
}
public class CustomExceptionHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EligibleAge age = new EligibleAge(18);
		
		try {
			age.CheckAge(12);
		}
		catch(AgeExceptionHandling e) {
			System.out.println(e.getMessage()+": "+e);
		}
	}

}
