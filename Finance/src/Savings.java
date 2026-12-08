
public class Savings extends Account {
	private double interestRate;
	
	Savings(double rate){
		super();
		interestRate = rate;
	
	}
	
	public void applyInterest() {
		double interest = getBalance() * interestRate;
		setBalance(getBalance() + interest);
		
	}
	
	@Override
	public String toString() {
		return super.toString() + " rate: " + interestRate;
	}
	
}
