
public class Equity extends Investment {

	private double balance;
	private String name;
	private int numShares;
	private double price;
	
	Equity(String n, int amount, double currentPrice){
		name = n;
		numShares = amount;
		price = currentPrice;
		balance = price * numShares;
	}
	
	public double getBalance() {
		return balance;
	}
	
	@Override
	public String toString() {
		return "name: " + name + " # shares: " + numShares 
				+ " Balance:" + balance;  
	}
}
