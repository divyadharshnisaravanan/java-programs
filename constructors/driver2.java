package constructors;

public class driver2 {
	public static void main(String[] args) {
		bankaccount a=new bankaccount(12345, "alia", 5000);
	    a.details();
	    a.deposit(1000);
	    a.checkbalance();
	}

	
}
