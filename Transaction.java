package project2458345;

public class Transaction {
	public void transfer(Account sourceAccount, Account destinationAccount, int amount) {
		if (sourceAccount.getBalance() >= amount) {
			
			sourceAccount.setBalance(sourceAccount.getBalance()- amount);
			destinationAccount.setBalance(destinationAccount.getBalance()+ amount);
			
			System.out.println("Transfer Approved");
			}else {
			System.out.println("Insufficient funds");
		}
	}

}
