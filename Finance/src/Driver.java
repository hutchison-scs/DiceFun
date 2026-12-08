import java.util.ArrayList;

public class Driver {

	public static void main(String[] args) {
		
		
		Savings s = new Savings(.05); // 5 % interest
		s.deposit(100000);
		System.out.println(s);
		
		s.applyInterest();
		System.out.println(s);
		
		Equity stock = new Equity ("IBM", 50, 230.34);
		System.out.println(stock);
		
		ArrayList<Investment> investments = new ArrayList<>();
		investments.add(stock);
		investments.add(s);
		

		double netWorth = 0.0;
		for (Investment investment: investments) {
			netWorth += investment.getBalance();
		}
		
		System.out.format("You are worth $%.2f\n", netWorth);
		
	}
}
