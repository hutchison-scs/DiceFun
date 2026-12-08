
public class Account extends Investment {
	private int id;
	private double balance;

	private static int nextID = 1;

	Account() {
		id = nextID++;
		balance = 0;
	}

	public void deposit(double amount) {
		balance += amount;
	}
	
	public double getBalance() {
		return balance;
	}

	public void setBalance(double amount) {
		balance = amount;
	}
	
	public void withdrawal(double amount) throws Exception {
		if (amount <= balance) {
			balance -= amount;
		} else {
			throw new Exception("Amount is too much!!");
		}
	}

	@Override
	public String toString() {
		return "ID: " + id + " Balance: " + balance;
	}

}
