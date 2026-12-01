package constructors;

public class bankaccount {
	long accno;
	String accname;
	double balance;

	public bankaccount() {
		
	}
	public bankaccount(long accno, String accname) {
		this.accno=accno;
		this.accname=accname;
	}
	public bankaccount(long accno, String accname, double balance) {
		this.accno=accno;
		this.accname=accname;
		this.balance=balance;
	}
	public void deposit(double amount) {
		balance=balance+amount;
	}
	public void checkbalance() {
		System.out.println(balance);
		
	}
	public void details() {
		System.out.println(accno);
		System.out.println(accname);
		
	}
	
	

}
