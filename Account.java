package project2458345;

public class Account extends Customer {
	private int balance;
	private int accountNumber;
	
	public Account(String fName, String lName, int accountNumber,  int balance) {
		
		setFirstName(fName);
		setLastName(lName);
		
		this.balance= balance;
		this.accountNumber= accountNumber;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public void deposit(int amount) {
		balance +=amount;
	}
	public void withdraw(int amount) {
		if (amount <= balance) {
			balance -=amount;
			}else {
				System.out.println("Insufficient funds");
			}
			}

}